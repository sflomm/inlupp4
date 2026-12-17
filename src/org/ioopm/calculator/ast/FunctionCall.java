//package
package org.ioopm.calculator.ast;
import java.util.ArrayList;

public class FunctionCall extends SymbolicExpression{
    private String identifier;
    private ArrayList<SymbolicExpression> arguments;
    public FunctionCall(String identifier, ArrayList<SymbolicExpression> arguments){
        this.arguments = arguments;
        this.identifier = identifier;
    }
    @Override
    public boolean equals(Object obj) {
        if(obj instanceof FunctionCall){
            return equals(obj);
        }else{return false;}
    }
    public boolean equals(FunctionCall obj){
        return this.identifier.equals(obj.identifier) && this.arguments.equals(obj.arguments);
    }
    public String toString(){
        return this.identifier;
    }
    public ArrayList<SymbolicExpression> getArguments(){
        return this.arguments;
    }
}