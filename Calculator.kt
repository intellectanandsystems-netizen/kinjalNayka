fun main() {

    println("Enter a two Numbers")
    println("Enter a 1 Number")
    var firstno: Int = Integer.valueOf(readln())

    println("Enter a 2 Number")
    var secondno: Int = Integer.valueOf(readln())

    println("For this,choose one that you want to Calculate")
    println("1 + ")
    println("2 -  ")
    println("3 *  ")
    println("4 /  ")
    println("Enter your choice  ")
    var choice: Int = Integer.valueOf(readln());

    var ans = 1 + 2

    if (choice == 1) {
        var ans = 1 + 2
        println("$ans")
    } else if (choice == 2) {
        var ans = 1 - 2
        println("$ans")
    } else if (choice == 3) {
        var ans = 1 * 2
        println("$ans")
    } else {
        var ans = 1 / 2
        println("$ans")
    }
}