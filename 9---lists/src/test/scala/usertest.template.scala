//test: Test

import org.scalatest.funsuite.AnyFunSuite

import ListStuff.*

class Test extends AnyFunSuite {

  // sample tests for between

  test ("between Nil") {
    assertResult (0) { between(Nil) }
  }

  test ("between 0,1,0") {
    assertResult (1) { between(List(0,1,0)) }
  }

  test ("between 0,0,1,0,2,0") {
    assertResult (1) { between(List(0,0,1,0,2,0)) }
  }

  // sample tests for zap
  
  test ("zap 0,0,0") {
    assertResult (List(0,0,0)) { zap(List(0,0,0)) }
  }
  
  test ("zap 0,0,1,0") {
    assertResult (List(0,0,0)) { zap(List(0,0,1,0)) }
  }

  test ("zap 0,42,0,43,0") {
    assertResult (List(0,0,0)) { zap(List(0,42,0,43,0)) }
  }

  // sample tests for dedup

  test ("dedup Nil") {
    assertResult (Nil) { dedup(Nil) }
  }

  test ("dedup 1") {
    assertResult (List(1)) { dedup(List(1)) }
  }

  test ("dedup 2,2,1,1,2,2") {
    assertResult (List(2,1,2)) { dedup(List(2,2,1,1,2,2)) }
  }

}
