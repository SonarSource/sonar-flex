if (booleanVariable == true) {  // Noncompliant {{Compare the expression directly instead of comparing it with a boolean literal.}}
}
if (booleanVariable != true) {  // Noncompliant
}

if (booleanVariable != x) {     // OK
}

if (booleanVariable) {          // OK
}
if (!booleanVariable) {         // OK
}
if (super.someMethod()) {       // OK
}
