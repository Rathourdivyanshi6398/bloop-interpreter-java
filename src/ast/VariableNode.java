package ast;

import runtime.Environment;

/**
 * Immutable leaf node holding a variable NAME (not its value).
 * Example: in print x the identifier x becomes VariableNode("x").
 *
 * evaluate() looks up the name in Environment at runtime.
 * Uses Optional.orElseThrow() to fail fast with a clear error message
 * instead of returning null and crashing later with a confusing NPE.
 *
 */
public final class VariableNode implements Expression {
    private final String name;
    // Uses Optional to handle the case where the variable does not exist yet.

    public VariableNode(String name){
        this.name = name;
    }

    // Look up the variable in env.
// env.get(name) returns Optional<Object> - the variable may not exist.
    public Object evaluate(Environment env) {
        try {
            return env.get(name)
                    .orElseThrow(() ->
                            new RuntimeException("Undefined variable: '" + name + "'"));
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }
    public String getName(){
        return name;
    }
    public String toString(){
        return "VariableNode(" + name + ")";
    }
}