fun main() {
    println("Enter a Number")
    var n: Int = Integer.valueOf(readln())

    if (n % 2 == 0)
        println("Number is Even")
    else
        println("Number is Odd")

    if (n > 0)
        println("Number is Positive")
    else if (n < 0)
        println("Number is Negative")
    else
        println("Number is Zero")
}