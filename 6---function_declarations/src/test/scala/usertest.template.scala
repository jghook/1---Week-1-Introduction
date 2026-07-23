//test: Test

// test of the solution

import org.scalatest.funsuite.AnyFunSuite

import Ints.*

class Test extends AnyFunSuite:

  test ("max 0 0") {
    assertResult (0) { max(0,0) }
  }
 
  // Add your tests here!

