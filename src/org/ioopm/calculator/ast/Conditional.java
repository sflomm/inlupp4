package org.ioopm.calculator.ast;

import org.ioopm.calculator.ast.SymbolicExpression;

public class Conditional extends SymbolicExpression{
    private final SymbolicExpression lhs;
    private final String op;
    private final SymbolicExpression rhs;
    private final SymbolicExpression thenBranch;
    private final SymbolicExpression elseBranch;

    public Conditional(SymbolicExpression lhs,
                       String op,
                       SymbolicExpression rhs,
                       SymbolicExpression thenBranch,
                       SymbolicExpression elseBranch) {
        this.lhs = lhs;
        this.op = op;
        this.rhs = rhs;
        this.thenBranch = thenBranch;
        this.elseBranch = elseBranch;
    }
    //get funktioner till alla fält, setters behövs inte

    public SymbolicExpression getLhs(){
        return this.lhs;
    }
    public SymbolicExpression getRhs(){
        return this.rhs;
    }

    public String getOp(){
        return this.op;
    }
    public SymbolicExpression getThenBranch(){
        return this.thenBranch;
    }
    public SymbolicExpression getElseBranch(){
        return this.elseBranch;
    }

    @Override
    public SymbolicExpression accept(Visitor v) {
        return v.visit(this);
    }
    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
            if (!(other instanceof Conditional)) return false;
        Conditional that = (Conditional) other;
        return this.lhs.equals(that.lhs)
        && this.op.equals(that.op)
        && this.rhs.equals(that.rhs)
        && this.thenBranch.equals(that.thenBranch)
        && this.elseBranch.equals(that.elseBranch);
}
    
}