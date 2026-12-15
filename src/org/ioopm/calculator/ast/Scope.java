package org.ioopm.calculator.ast;

public class Scope extends SymbolicExpression {
     private SymbolicExpression expr;
     public Scope(SymbolicExpression expr) {
        this.expr = expr; 
        };

    public SymbolicExpression getExpr() {
        return this.expr;
    }

public SymbolicExpression accept(Visitor v) {
    return v.visit(this);
}

@Override
public String toString() {
    return "{" + this.expr.toString() + "}";
}

public boolean equals(Object other) {
    if (other!= null && other.getClass() == this.getClass()) {
        return equals((Scope) other);
    } else {
        return false;
    }
    }

public boolean equals(Scope other) {
    if (other.expr.equals(this.expr)) {
        return true;
    } else {
        return false;
    }
}
}





