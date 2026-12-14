package org.ioopm.calculator.ast;


public class Exp extends Unary 
{
  /**
   * Creates an exponential expression.
   * @param expr the expression to which the exponential function is applied
  */
  public Exp(SymbolicExpression expr) 
  {
    super(expr);
  }

  @Override
public SymbolicExpression accept(Visitor v) {
    return v.visit(this);
}

  /**
   * Returns the name of the exponential function, "exp".
   * @return the string "exp"
   */
  public String getName()
  {
    return "exp";
  }

  /**
   * Returns the operator priority of the exponential function.
   * @return the priority value 3
  */
  public int getPriority() {
    return 3;
  }
}
