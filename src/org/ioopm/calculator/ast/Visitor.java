package org.ioopm.calculator.ast;
public interface Visitor {
    public SymbolicExpression visit(Addition n);
    public SymbolicExpression visit(Assignment n);
    public SymbolicExpression visit(Clear n);
    public SymbolicExpression visit(Constant n);
    public SymbolicExpression visit(Cos n);
    public SymbolicExpression visit(Division n);
    public SymbolicExpression visit(Exp n);
    public SymbolicExpression visit(Log n);
    public SymbolicExpression visit(Multiplication n);
    public SymbolicExpression visit(Negation n);
    public SymbolicExpression visit(Quit n);
    public SymbolicExpression visit(Sin n);
    public SymbolicExpression visit(Subtraction n);
    public SymbolicExpression visit(Variable n);
    public SymbolicExpression visit(Vars n);
    public SymbolicExpression visit(NamedConstant n);
    public SymbolicExpression visit(Scope v);
    public SymbolicExpression visit(Conditional v);
    public SymbolicExpression visit(FunctionDeclaration d);
    public SymbolicExpression visit(FunctionCall f);
    public SymbolicExpression visit(End e);
}