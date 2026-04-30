package ast;
import runtime.Environment;


 // Contract for anything that evaluates to a value in BLOOP.

  // Every expression node (NumberNode, StringNode, VariableNode, BinaryOpNode)
  // implements this interface. The Parser stores all nodes as Expression references
  // and calls evaluate() without needing to know the specific type – polymorphism.

@FunctionalInterface
public interface Expression {


     // Evaluate this expression using the current variable state.

    Object evaluate(Environment env);
}