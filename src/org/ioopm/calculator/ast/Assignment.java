package org.ioopm.calculator.ast;

public class Assignment extends Binary 
{
  /**
   * Creates an assignment expression.
   * @param lhs the expression whose value will be assigned
   * @param rhs the variable that will receive the value
  */
  public Assignment(SymbolicExpression lhs, SymbolicExpression rhs)
  {
    super(lhs, rhs);
  }

  @Override
public SymbolicExpression accept(Visitor v) {
    return v.visit(this);
}

  /**
   * Returns the assignment operator, "=".
   * @return the string "="
  */
  public String getName()
  {
    return "=";
  }
}
