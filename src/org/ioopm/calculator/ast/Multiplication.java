package org.ioopm.calculator.ast;

public class Multiplication extends Binary 
{
  /**
   * Creates a multiplication expression with a left-hand and right-hand operand.
   * @param lhs the left-hand operand
   * @param rhs the right-hand operand
  */
  public Multiplication(SymbolicExpression lhs, SymbolicExpression rhs)
  {
    super(lhs, rhs);
  }

  @Override
public SymbolicExpression accept(Visitor v) {
    return v.visit(this);
}

  /**
   * Returns the multiplication operator, "*".
   * @return the string "*"
  */
  public String getName()
  {
    return "*";
  }

  /**
   * Returns the operator priority of multiplication.
   * @return the priority value 2
  */
  public int getPriority() {
    return 2;
  }
}
