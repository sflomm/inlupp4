package org.ioopm.calculator.ast;

public class Negation extends Unary 
{
  /**
   * Creates a negation expression.
   * @param expr the expression to be negated
  */
  public Negation(SymbolicExpression expr)
  {
    super(expr);
  }

  @Override
public SymbolicExpression accept(Visitor v) {
    return v.visit(this);
}

  /**
   * Returns the negation operator, "-".
   * @return the string "-"
  */
  public String getName()
  {
    return "-";
  }

  /**
   * Returns the operator priority of negation.
   * @return the priority value 3
  */
  public int getPriority() {
    return 3;
  }
}
