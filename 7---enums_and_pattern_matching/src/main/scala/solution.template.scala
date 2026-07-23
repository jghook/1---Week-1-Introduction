enum Tree:
  case Leaf(v: Int)
  case Node(l: Tree, v: Int, r: Tree) 
import Tree.*

object Tree:

  def sum(t : Tree) : Int =
    t match 
      case Leaf(v) => v
      case Node(l,v,r) => sum(l) + v + sum(r)
    
  def depth(t : Tree) : Int = 
    throw new Error("todo") // remove this line and put your code here

  def swap(t: Tree) : Tree =
    throw new Error("todo") // remove this line and put your code here


