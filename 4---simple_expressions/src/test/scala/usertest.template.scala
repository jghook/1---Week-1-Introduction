//test: Test

import Solution.*

import org.scalatest.funsuite.AnyFunSuite

class Test extends AnyFunSuite:

  test("Should be 42") {
    assert(fortyPlusTwo() == 42)
  }
  
  test("Should be 12") {
    assert(threeTimesFour() == 12)
  }

