<!--ENABLE_HARDWRAPS-->

Lists are a heavily used data type in Scala.  A list is an _immutable_ sequence of values, all drawn from one type, represented by a (singly) linked list of memory cells with a marker at the end.

In the Scala library, lists are defined by case classes roughly equivalent to this enum:

```scala
enum List[+A]:
  case Nil extends List[Nothing]
  case ::[A] (head: A, tail: List[A]) extends List[A]
```

which expand to something like these case class definitions:

```scala
sealed abstract class List[+A]
case object Nil extends List[Nothing]
case class ::[A] (head: A, tail: list[A]) extends List[A]
```

Here the ``A`` is a type parameter that must be instantiated when the list is used. (Don't worry about the ``[+A]`` or the ``[Nothing]`` at the moment.) A list is either empty (pronounced "_nil_") or is a non-empty memory cell (pronounced "_cons_") containing a value (the "_head_") and another list (the "_tail_"). 

We can create and pattern match on lists using the ``::`` and ``Nil`` constructors, or using a multi-arity constructor ``List().`` Note that ``::`` is a somewhat special constructor in that it appears _infix_ between its operands, and it is right-associative.
The solution template gives code that uses pattern matching to implement three simple functions over lists.

For more details, see the Scala documentation on [lists](https://docs.scala-lang.org/scala3/book/collections-classes.html#list) and [pattern matching](https://docs.scala-lang.org/tour/pattern-matching.html).

Your task is to complete the remaining three definitions in the solution template, so that the visible tests and hidden spec tests pass.  
(Note: the template won't compile in its present form.)