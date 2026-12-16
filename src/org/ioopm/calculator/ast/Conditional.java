package org.ioopm.calculator.ast;

//package org.ioopm.calculator.ast;

public class Conditional {
    public Conditional{
        
    }
 
    public SymbolicExpression accept(Visitor v) {
    return v.visit(this);
}   
}