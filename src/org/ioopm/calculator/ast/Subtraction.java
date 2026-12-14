package org.ioopm.calculator.ast;

public class Subtraction extends Binary 
{
  /**
   * Creates a subtraction expression with a left-hand and right-hand operand.
   * @param lhs the left-hand operand
   * @param rhs the right-hand operand
  */
  public Subtraction(SymbolicExpression lhs, SymbolicExpression rhs)
  {
    super(lhs, rhs);
  }

  @Override
public SymbolicExpression accept(Visitor v) {
    return v.visit(this);
}

  /**
   * Returns the subtraction operator, "-".
   * @return the string "-"
   */
  public String getName()
  {
    return "-";
  }

  /**
   * Returns the operator priority of subtraction.
   * @return the priority value 1
  */
  public int getPriority() {
    return 1;
  }
}
