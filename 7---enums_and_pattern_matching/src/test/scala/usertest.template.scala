//test: Test

// test of the solution

import org.scalatest.funsuite.AnyFunSuite

import Tree.*

class Test extends AnyFunSuite {
  
  test ("depth 0") {
    assertResult (0) (depth(Leaf(42)))
  }

  test ("depth 3") {
    assertResult (3) (depth(Node(Node(Leaf(1),2,Leaf(3)),4,Node(Node(Leaf(5),6,Leaf(7)),8,Leaf(9)))))
  }

  test ("swap 42") {
    assertResult (Leaf(42)) {swap(Leaf(42))}
  }

  test ("swap 12345l") {
    assertResult (Node(Leaf(5),4,Node(Leaf(3),2,Leaf(1)))) {swap(Node(Node(Leaf(1),2,Leaf(3)),4,Leaf(5)))}
  }

  def sanity(t:Tree) : Boolean = depth(swap(t)) == depth(t) && sum(swap(t)) == sum(t) && swap(swap(t)) == t

  test ("sanity13l") {
    assert (sanity(Node(Leaf(1),2,Node(Leaf(3),4,Node(Leaf(5),6,Node(Leaf(7),8,Node(Leaf(9),10,Node(Leaf(11),12,Leaf(13)))))))))
  }

}

