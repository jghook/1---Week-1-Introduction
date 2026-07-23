//test: Test

// test of the solution

import org.scalatest.funsuite.AnyFunSuite

import Calc.*

class Test extends AnyFunSuite {

  test ("remainder of dividing 3 by 2") {
    assertResult (1) {
      rem(3,2)
    }
  }
  
  test ("remainder of dividing 3 by 2, again") {
    assert (rem(3,2) >= 1 && rem(3,2) <= 1)
  }

  test ("zero divisor") {
    intercept[ArithmeticException] {
      rem(2,0)
    }
  }
  
  // Experiment with additional tests here 

}

