class Nov26 {


}

class Child :Parent(){

    companion object {
        const val DEMO_STATIC = "testing static"


        fun subtract (a: Int, b: Int) :Int{
            return b-a
        }
    }

    override fun add(a: Int, b: Int) : Int{
        return a +a+b+b
    }

}
open class Parent {
   open fun add(a: Int , b: Int) : Int{
        return a+b
    }

    fun multiply(a: Int , b: Int) : Int{
        return a*b
    }
}

fun main(){


  println("Sum is ${Child().add(5,6)}")
  println("Multiply is ${Parent().multiply(5,6)}")

  println("Static String is ${Child.DEMO_STATIC  }")
  println("Subtraction is ${Child.subtract(5,10)  }")
}