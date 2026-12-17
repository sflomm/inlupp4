package org.ioopm.calculator;
import org.ioopm.calculator.ast.EvaluationVisitor;
import org.ioopm.calculator.ast.FunctionDeclaration;

import java.io.IOException;
import java.util.Scanner;
import org.ioopm.calculator.ast.Environment;
import org.ioopm.calculator.ast.IllegalAssignmentException;
import org.ioopm.calculator.ast.Quit;
import org.ioopm.calculator.ast.Vars;
import org.ioopm.calculator.ast.Clear;
import org.ioopm.calculator.ast.End;
import org.ioopm.calculator.ast.Variable;
import org.ioopm.calculator.ast.SymbolicExpression;
import org.ioopm.calculator.parser.CalculatorParser;
import org.ioopm.calculator.parser.IllegalExpressionException;
import org.ioopm.calculator.parser.SyntaxErrorException;
import org.ioopm.calculator.ast.ReassignmentChecker;

import org.ioopm.calculator.ast.NamedConstantChecker;

public class Calculator {

    public static void main(String[] args) throws IOException {
        boolean testMode = args.length > 0 
                        && args[0].equals("-test");

        runCalculator(testMode);
    }

    private static void runCalculator(boolean testMode) 
        throws IOException {

        final CalculatorParser parser = new CalculatorParser();
        final Environment store = new Environment();
        final EvaluationVisitor evaluator = new EvaluationVisitor();
        final declaredFunctions declaredFunctions = new declaredFunctions(); 
        NamedConstantChecker checker = new NamedConstantChecker();
        ReassignmentChecker reassigncheck = new ReassignmentChecker();
        Scanner scanner = new Scanner(System.in);

        boolean functionMode = false;
        FunctionDeclaration currentFunction = null;

        int expressionsEntered = 0;
        int successfullyEvaluated = 0;
        int fullyEvaluated = 0;

        System.out.println("Welcome to the parser!");

        while (true) {
            if (!testMode) {
                System.out.print("Please enter an expression: ");
                System.out.flush();
            }

            if (!scanner.hasNextLine()) {
              scanner.close();
                break;
            }

            String input = scanner.nextLine();

            // Parsing
            SymbolicExpression result;

            try {
                result = parser.parse(input);
            } catch (SyntaxErrorException e) {
                System.out.println(e.getMessage());
                continue;
            }

            if(result instanceof FunctionDeclaration){
                if (functionMode) {
                    System.out.println("Error: Nested function declarations");
                    continue;
                }

                currentFunction = (FunctionDeclaration) result;
                functionMode = true;
                continue;
            }

            if (result instanceof End) {
            if (!functionMode) {
                System.out.println("Error: Unexpected end");
                continue;
            }

    // TODO: Validate the function declaration

    store.addFunction(currentFunction.getName(), currentFunction);

    currentFunction = null;
    functionMode = false;
    continue;
}

if (functionMode) {
    currentFunction.getBody().add(result);
    continue;
}
            }

            // Commands
            if (result.isCommand()) {
                if (result == Quit.instance()) {
                    System.out.println("Goodbye!");
                    System.out.println("Expressions entered: " 
                        + expressionsEntered);
                    System.out.println("Successfully evaluated: " 
                        + successfullyEvaluated);
                    System.out.println("Fully evaluated: " 
                        + fullyEvaluated);
                    scanner.close();
                    break;

                } else if (result == Clear.instance()) {
                    store.clear();

                } else if (result == Vars.instance()) {
                    String list = store.toString();
                    System.out.println("(" + list + ")");
                }

            } else {

                // Evaluation
                expressionsEntered++;
                Environment backup = new Environment(store);

                try {
                    if (!checker.check(result) || !reassigncheck.check(result)) {
                         continue;
                    }
                    SymbolicExpression ans = evaluator.evaluate(result, store);
                    Variable v = new Variable("ans");

                    store.put(v, ans);

                    if (ans.isConstant()) {
                        fullyEvaluated++;
                    }

                    System.out.println(ans);
                    successfullyEvaluated++;

                } catch (SyntaxErrorException e) {
                    System.out.println("Invalid syntax, try again");
                    store.clear();
                    store.putAll(backup);

                } catch (IllegalExpressionException e) {
                    System.out.println("Illegal expression, try again");
                    e.printStackTrace();
                    store.clear();
                    store.putAll(backup);

                } catch (IllegalAssignmentException e) {
                    System.out.println(e.getMessage());
                    store.clear();
                    store.putAll(backup);
                }
            }
        }
    }
}