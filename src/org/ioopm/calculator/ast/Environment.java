package org.ioopm.calculator.ast;
import java.util.HashMap;
import java.util.TreeSet;

public class Environment extends HashMap<Variable, SymbolicExpression> {

  /**
   * Creates an empty environment for storing variable-value mappings.
  */
  public Environment()
  {
    super();
  }

  /**
   * Creates a copy of another environment.
   * @param other the environment to copy
  */
  public Environment(Environment other)
  {
    super(other);
  }

   @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Variables: ");

        TreeSet<Variable> vars = new TreeSet<>(this.keySet());

        for (Variable v : vars) {
            sb.append(v.toString());
            sb.append(" = ");
            sb.append(this.get(v));

            if (!v.equals(vars.last())) {
                sb.append(", ");
            }
        }

        return sb.toString();
    }
}
