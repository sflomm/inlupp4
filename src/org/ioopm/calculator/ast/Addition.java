package org.ioopm.calculator.ast;

public class Addition extends Binary
{
  /**
   * Creates an addition expression with a left-hand and right-hand operands.
   * @param lhs the left-hand operand
   * @param rhs the right-hand operand
  */
  public Addition(SymbolicExpression lhs, SymbolicExpression rhs)
  {
    super(lhs, rhs);
  }

  @Override
public SymbolicExpression accept(Visitor v) {
    return v.visit(this);
}

  /**
   * Returns the addition operator "+".
   * @return the string "+"
  */
  public String getName()
  {
    return "+";
  }

  /**
   * Returns the priority of the addition operator.
   *
   * @return the priority value 1
  */
  public int getPriority() {
    return 1;
  }
}
