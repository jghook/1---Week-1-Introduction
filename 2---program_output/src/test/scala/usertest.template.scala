//test: Test

// test of the solution

import org.scalatest.funsuite.AnyFunSuite

import Solution.*

class Test extends AnyFunSuite:

  test ("f returns its argument") {
    assertResult (42) { f(42) }
   }

