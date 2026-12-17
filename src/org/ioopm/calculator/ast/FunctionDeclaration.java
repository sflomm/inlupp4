package org.ioopm.calculator.ast;

import java.util.ArrayList;

public  class FunctionDeclaration extends SymbolicExpression{
    private String name;
    private ArrayList<Variable> parameter;
    private Sequence body;
    public FunctionDeclaration(){

    }
    public boolean isFunctionDeclaration(){
        return true;
    }
    public ArrayList<Variable> getParameters(){
        return this.parameter;
    }

    @Override
    public String getName(){
        return this.name;
    }
    
}