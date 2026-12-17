package org.ioopm.calculator.ast;

import java.util.ArrayList;
import java.util.List;

import org.ioopm.calculator.parser.IllegalExpressionException;

public class EvaluationVisitor implements Visitor {
        private ScopeEnvironment env;

    public SymbolicExpression evaluate(SymbolicExpression expr, Environment env) {
    this.env = new ScopeEnvironment(env);
    return expr.accept(this);
}

    //Binary
    
    public SymbolicExpression visit(Addition n) {
        // Visit the left hand side and right hand side subexpressions
        SymbolicExpression left = n.getLhs().accept(this);
        SymbolicExpression right = n.getRhs().accept(this);

        if (left.isConstant() && right.isConstant()) {
            return new Constant(left.getValue() + right.getValue());
        } else {
            return new Addition(left, right);
        }
    }

     @Override
    public SymbolicExpression visit(Subtraction n) {
    SymbolicExpression lhs = n.getLhs().accept(this);
    SymbolicExpression rhs = n.getRhs().accept(this);

    if (lhs.isConstant() && rhs.isConstant()) {
        return new Constant(lhs.getValue() - rhs.getValue());
    } else {
        return new Subtraction(lhs, rhs);
    }
}

    @Override
    public SymbolicExpression visit(Multiplication n) {
    SymbolicExpression lhs = n.getLhs().accept(this);
    SymbolicExpression rhs = n.getRhs().accept(this);

    if (lhs.isConstant() && rhs.isConstant()) {
        return new Constant(lhs.getValue() * rhs.getValue());
    } else {
        return new Multiplication(lhs, rhs);
    }
}

    @Override
    public SymbolicExpression visit(Division n) {
    SymbolicExpression lhs = n.getLhs().accept(this);
    SymbolicExpression rhs = n.getRhs().accept(this);

    if (lhs.isConstant() && rhs.isConstant()) {
        return new Constant(lhs.getValue() / rhs.getValue());
    } else {
        return new Division(lhs, rhs);
    }
}

    @Override
    public SymbolicExpression visit(Assignment n) {
    SymbolicExpression lhs = n.getLhs().accept(this);
    SymbolicExpression rhs = n.getRhs();

    if (rhs.isNamedConstant()) {
        throw new IllegalAssignmentException(
            "Error: cannot redefine named constant '" + rhs.toString() + "'"
        );
    } else if (lhs.isConstant() && rhs.isConstant()) {
        throw new IllegalAssignmentException(
            "Error: cannot assign constant to constant"
        );
    }

    Variable var = (Variable) rhs;

    env.put(var, lhs);
    return lhs;
}

    //Unary

    @Override
    public SymbolicExpression visit(Negation n) {
        SymbolicExpression expr = n.getExpr().accept(this);

        if (expr.isConstant()) {
            return new Constant(-expr.getValue());
        }

        return new Negation(expr);
    }

    @Override
    public SymbolicExpression visit(Sin n) {
        SymbolicExpression expr = n.getExpr().accept(this);

        if (expr.isConstant()) {
            return new Constant(Math.sin(expr.getValue()));
        }

        return new Sin(expr);
    }

    @Override
    public SymbolicExpression visit(Cos n) {
        SymbolicExpression expr = n.getExpr().accept(this);

        if (expr.isConstant()) {
            return new Constant(Math.cos(expr.getValue()));
        }

        return new Cos(expr);
    }

    @Override
    public SymbolicExpression visit(Exp n) {
        SymbolicExpression expr = n.getExpr().accept(this);

        if (expr.isConstant()) {
            return new Constant(Math.exp(expr.getValue()));
        }

        return new Exp(expr);
    }

    @Override
    public SymbolicExpression visit(Log n) {
    SymbolicExpression expr = n.getExpr().accept(this);

    if (expr.isConstant()) {
        return new Constant(Math.log(expr.getValue()));
    }

    return new Log(expr);
}

    //Atoms

    @Override
    public SymbolicExpression visit(Constant n) {
        return n;
    }

    @Override
    public SymbolicExpression visit(NamedConstant n) {
        return new Constant(n.getValue());
    }

    @Override
    public SymbolicExpression visit(Variable n) {
        SymbolicExpression value = env.get(n);

        if (value != null) {
            return value;
        }

        return n;
    }

    //Commands

    @Override
    public SymbolicExpression visit(Quit n) {
        throw new UnsupportedOperationException(
            "Quit cannot be evaluated"
        );
    }

    @Override
    public SymbolicExpression visit(Clear n) {
        throw new UnsupportedOperationException(
            "Clear cannot be evaluated"
        );
    }

    @Override
    public SymbolicExpression visit(Vars n) {
        throw new UnsupportedOperationException(
            "Vars cannot be evaluated"
        );
}

    @Override
    public SymbolicExpression visit(Scope s) {
    env.pushEnvironment();
    SymbolicExpression result = s.getExpr().accept(this);
    env.popEnvironment();
        return result;
}
    @Override
    public SymbolicExpression visit(Conditional c) {
        /*
        SymbolicExpression lhs = c.getLhs();
        SymbolicExpression rhs = c.getRhs();
        String op = c.getOp();
        SymbolicExpression thenBranch = c.getThenBranch();
        SymbolicExpression elseBranch = c.getElseBranch();
        */
        SymbolicExpression lhsVal = c.getLhs().accept(this);
        SymbolicExpression rhsVal = c.getRhs().accept(this);

        if (!lhsVal.isConstant() || !rhsVal.isConstant()) {
        throw new IllegalExpressionException("Error: cannot compare unbound variable");
    }
        double left = lhsVal.getValue();
        double right = rhsVal.getValue();
        String op = c.getOp();

        boolean cond;
        switch (op) {
            case "<":
                cond = left < right;
                break;
            case ">":
                cond = left > right;
                break;
            case "<=":
                cond = left <= right;
                break;
            case ">=":
                cond = left >= right;
                break;
            case "==":
                cond = left == right;
                break;
        
            default: throw new IllegalExpressionException("Error: unknown operator '" + op + "'");
                //break;
        }
        if (cond) {
        return c.getThenBranch().accept(this);
    } else {
        return c.getElseBranch().accept(this);
    }
    }
    @Override
    public SymbolicExpression visit(FunctionCall f) {
    FunctionDeclaration declaration = env.getFunction(f.getName());

    List<Variable> parameters = declaration.getParameters();
    List<SymbolicExpression> arguments = f.getArguments();

    // Evaluate arguments in the calling scope
    List<SymbolicExpression> evaluatedArgs = new ArrayList<>();

    for (SymbolicExpression arg : arguments) {
        evaluatedArgs.add(arg.accept(this));
    }

    env.pushEnvironment();

    try {
        // Bind arguments to local parameters
        for (int i = 0; i < parameters.size(); i++) {
            env.put(parameters.get(i), evaluatedArgs.get(i));
        }

        // Evaluate the function body
        return declaration.getBody().accept(this);
    } finally {
        env.pop();
    }
}
    public SymbolicExpression visit(FunctionDeclaration d){
        //env.addFunction(d);
        return d;
    }
    
    public SymbolicExpression visit(End e){
        return e;
        //return d;
        //visit(FunctionDeclaration);
    }


}