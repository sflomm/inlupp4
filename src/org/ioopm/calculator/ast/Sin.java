package org.ioopm.calculator.ast;

public class Sin extends Unary  {
  
  /**
   * Creates a sine expression.
   * @param expr the expression to which the sine function is applied
  */
  public Sin(SymbolicExpression expr)
  {
    super(expr);
  }

  @Override
public SymbolicExpression accept(Visitor v) {
    return v.visit(this);
}

  /**
   * Returns the name of the sine function, "sin".
   * @return the string "sin"
  */
  public String getName()
  {
    return "sin";
  }

  /**
   * Returns the operator priority of the sine function.
   * @return the priority value 3
  */
  public int getPriority() {
    return 3;
  }
}

