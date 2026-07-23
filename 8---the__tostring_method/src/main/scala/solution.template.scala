enum Tree:
    override def toString : String = Printer.print(this)
    case Leaf(v: Int) 
    case Node(l: Tree, v: Int, r: Tree) 
export Tree.*

object Printer:
  def print(x:Tree) = 
      throw new Error("todo")  // replace this line with your code

