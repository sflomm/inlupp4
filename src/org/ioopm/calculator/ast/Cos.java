package org.ioopm.calculator.ast;

public class Cos extends Unary {
  
  /**
   * Creates a cosine expression.
   * @param expr the expression to which the cosine function is applied
  */
  public Cos(SymbolicExpression expr)
  {
    super(expr);
  }

  @Override
public SymbolicExpression accept(Visitor v) {
    return v.visit(this);
}

  /**
   * Returns the name of the cosine function, "cos".
   * @return the string "cos"
  */
  public String getName()
  {
    return "cos";
  }

  /**
   * Returns the operator priority of the cosine function.
   * @return the priority value 3
  */
  public int getPriority() {
    return 3;
  }
}
