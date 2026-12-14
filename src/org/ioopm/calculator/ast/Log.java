package org.ioopm.calculator.ast;

public class Log extends Unary 
{
  /**
   * Creates a logarithm expression.
   * @param expr the expression to which the natural logarithm is applied
  */
  public Log(SymbolicExpression expr) {
    super(expr);
  }

  @Override
public SymbolicExpression accept(Visitor v) {
    return v.visit(this);
}

  /**
   * Returns the name of the logarithm function, "log".
   * @return the string "log"
   */
  public String getName()
  {
    return "log";
  }

  /**
   * Returns the operator priority of the logarithm function.
   * @return the priority value 3
  */
  public int getPriority() {
    return 3;
  }
}
