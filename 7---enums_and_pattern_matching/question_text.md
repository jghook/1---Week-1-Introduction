Enums are a Scala language feature we will be using frequently throughout the course. This assignment focuses on the basic use of enums. See the Scala documentation on [enums](https://docs.scala-lang.org/scala3/reference/enums/enums.html) and [pattern matching](http://docs.scala-lang.org/tour/pattern-matching.html). (Enums are just "syntactic sugar" on top of [case classes](http://docs.scala-lang.org/tour/case-classes.html), so it is worth understanding a bit about them as well.)

For example, binary trees with odd numbers of values can be built from singleton trees (`Leaf(v)`) carrying a single value `v` and binary nodes (`Node(l, v, r)`) carrying an integer value `v` and left and right child trees (`l` and `r`).  The `sum` function gives an example of how pattern matching and recursion can be used to compute over a tree.  The test template shows how trees can be constructed.

Define the following two functions on these binary trees:

- `depth(t : Tree) : Int` returns the depth of the tree, i.e. the number of edges in the longest path from the root to any leaf. 

- `swap(t : Tree) : Tree` returns a new tree, identical to the one passed as argument except that the children of each node are swapped,
so the left child becomes the right child and vice-versa. 

As a sanity check, for every tree `t` it should be the case that `depth(swap(t)) == depth(t)` and `sum(swap(t)) == sum(t)` and `swap(swap(t)) == t`

The code should compile already, but you'll need to implement the `depth` and `swap` functions properly in order to make the specification tests pass. Don't forget that you will get much better feedback about errors if you write your own tests!

