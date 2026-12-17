package org.ioopm.calculator.ast;

public  class FunctionDeclaration extends SymbolicExpression{
    private String name;
    private SymbolicExpression parameter;
    private Sequence body;
    public FunctionDeclaration(){

    }
    public boolean isFunctionDeclaration(){
        return true;
    }
    
}