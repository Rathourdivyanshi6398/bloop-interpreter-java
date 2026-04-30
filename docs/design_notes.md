# BLOOP Interpreter – Design Notes

## Overview

This document explains the key design decisions made during the development of the BLOOP interpreter. Each decision is explained with reasoning.

---

## 1. Why Three Separate Packages (lexer, ast, runtime, parser, interpreter)?

**Decision:**  
Separate the pipeline into five packages with one clear job each.

**Reason:**  
This follows the Separation of Concerns principle. A bug in the Tokenizer
cannot affect the Parser because they are completely independent. Testing each 
stage in isolation is straightforward. If we want to add a new operator, we know
exactly which files to change (TokenType, BinaryOpNode, Parser) and which files 
will not be affected (Token, Environment, Main).

**Alternative considered:**  
One large class with everything. Rejected because a single bug would have been 
nearly impossible to locate.

---

## 2. Why is Token Immutable?

**Decision:**  
Token is a final class with private final fields and no setters.

**Reason:**  
A token represents a fact about the source code. The fact that "put" appeared on 
line 1 never changes after the Tokenizer creates it. Immutability prevents any code from
accidentally mutating a token and creating hard-to-debug errors. Making the class final 
also prevents subclasses from overriding methods and breaking immutability.

---

## 3. Why Optional<T> Instead of null?

**Decision:**  
Environment.get() returns Optional<Object>. VariableNode uses orElseThrow(). scanString() returns Optional<Token>.

**Reason:**  
Returning null forces every caller to remember to check for null. They often forget,
and the program crashes at a confusing location far from where the null was produced.
Optional forces the caller to handle the absent case explicitly. The error message 
"Undefined variable: 'x'" is far more useful than "NullPointerException at BinaryOpNode.
java line 47".

---

## 4. Why Does BinaryOpNode.Operator Use BiFunction?

**Decision:**  
Each Operator enum constant stores its calculation as a BiFunction<Double, Double, Object> 
instead of using an if-else chain in evaluate().

**Reason:**  
This follows the Open/Closed Principle. Adding a new operator only requires adding one enum
constant — existing code does not change. With an if-else chain, every new operator would 
require modifying existing code, increasing the risk of breaking functionality that already
works.

---