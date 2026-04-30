package ast;

import runtime.Environment;

/**
 * Immutable leaf node holding a numeric literal from BLOOP source code.
 * Example: the 10 in put 10 into x becomes NumberNode(10.0).
 *
 * Leaf node: has no children. evaluate() returns the stored value directly.
 * Uses Double (wrapper) not double (primitive) because evaluate() returns Object.
 *
 */
public final class NumberNode implements Expression {

    private final Double value;  // stored as Double so it can be returned as Object

    // Constructor to set the value once.
    // Value cannot be changed later.
    public NumberNode(Double value) {
        this.value = value;
    }

    // Returns the stored number.
    // env is not used because it is a constant.
    @Override
    public Object evaluate(Environment env) {
        return value;
    }

    public Double getValue() {
        return value;
    }
    // Returns string format of the node.
    @Override
    public String toString() {
        return "NumberNode(" + value + ")";
    }
}