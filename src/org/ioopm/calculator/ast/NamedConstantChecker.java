package org.ioopm.calculator.ast;

public class NamedConstantChecker implements Visitor {

    private String error;

    public boolean check(SymbolicExpression expression) {
        this.error = null;
        expression.accept(this);
        if (this.error != null) {
             System.out.println(this.error);
        }
        return this.error == null;
    }

    public String getError() {
        return this.error;
    }

    //Binary

    public SymbolicExpression visit(Addition a) {
        a.getLhs().accept(this);
        a.getRhs().accept(this);
        return null;
    }

    public SymbolicExpression visit(Subtraction s) {
        s.getLhs().accept(this);
        s.getRhs().accept(this);
        return null;
    }

    public SymbolicExpression visit(Multiplication m) {
        m.getLhs().accept(this);
        m.getRhs().accept(this);
        return null;
    }

    public SymbolicExpression visit(Division d) {
        d.getLhs().accept(this);
        d.getRhs().accept(this);
        return null;
    }

    public SymbolicExpression visit(Assignment a) {
        a.getLhs().accept(this);
        a.getRhs().accept(this);

        if (a.getRhs().isNamedConstant()) {
            this.error = "Illegal assignment: " + a;
        }

        return null;
    }

    //Unary

    public SymbolicExpression visit(Negation n) {
        n.getExpr().accept(this);
        return null;
    }

    public SymbolicExpression visit(Sin s) {
        s.getExpr().accept(this);
        return null;
    }

    public SymbolicExpression visit(Cos c) {
        c.getExpr().accept(this);
        return null;
    }

    public SymbolicExpression visit(Log l) {
        l.getExpr().accept(this);
        return null;
    }

    public SymbolicExpression visit(Exp e) {
        e.getExpr().accept(this);
        return null;
    }

    public SymbolicExpression visit(Constant c) {
        return null;
    }

    public SymbolicExpression visit(NamedConstant n) {
        return null;
    }

    public SymbolicExpression visit(Variable v) {
        return null;
    }

    //Commands

    public SymbolicExpression visit(Quit q) {
        return null;
    }

    public SymbolicExpression visit(Clear c) {
        return null;
    }

    public SymbolicExpression visit(Vars v) {
        return null;
    }

    @Override 
    public SymbolicExpression visit(Scope s) {
    s.getExpr().accept(this);
    return null;
}
    @Override
    public SymbolicExpression visit(Conditional c) {
        c.getLhs().accept(this);
        c.getRhs().accept(this);
        c.getThenBranch().accept(this);
        c.getElseBranch().accept(this);
        return c;
    }
}