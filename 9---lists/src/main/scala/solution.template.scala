object ListStuff:

  // EXAMPLE FUNCTIONS

  // return true iff x appears in xs
  def find (x:Int,xs:List[Int]) : Boolean =
    xs match 
      case y::rest => x==y || find(x,rest)
      case Nil => false
  
  // return true iff List(1,2,3) appears as a sublist of xs
  def find123 (xs:List[Int]) : Boolean =
    xs match 
      case 1::2::3::_ => true
      case _::rest => find123(rest)
      case Nil => false
  
  // return the new list that results from replacing each
  // adjacent pair of elements in xs with their sum
  // (if the list has odd length, the last element is undisturbed)
  def sumadj (xs:List[Int]) : List[Int] =
    xs match 
      case x::y::rest => (x+y)::sumadj(rest)
      case _ => xs
    
  // EXERCISES FOR YOU TO COMPLETE

  // return the first number in xs that appears between two 0's 
  // if there is no such number, return 0
  def between (xs:List[Int]) : Int = 
    xs match 
      // fill in here

  // return the new list that results from xs by removing each non-0 value
  // that directly separates two 0's in the list
  def zap (xs:List[Int]) : List[Int] =
    xs match 
      // fill in here

  // return the new list that results from xs by removing all elements that
  // are duplicates of the immediately preceding element.
  def dedup(xs:List[Int]) : List[Int] =
    xs match 
      // fill in here

