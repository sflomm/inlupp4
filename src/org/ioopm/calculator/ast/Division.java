package org.ioopm.calculator.ast;

/**
   * Creates a division expression with a numerator and denominator.
   * @param lhs the numerator
   * @param rhs the denominator
  */
public class Division extends Binary 
{
  public Division(SymbolicExpression lhs, SymbolicExpression rhs)
  {
    super(lhs, rhs);
  }

  @Override
public SymbolicExpression accept(Visitor v) {
    return v.visit(this);
}

  /**
   * Returns the division operator, "/".
   * @return the string "/"
  */
  public String getName()
  {
    return "/";
  }

  /**
   * Returns the operator priority of division.
   * @return the priority value 2
  */
  public int getPriority() {
    return 2;
  }
}
