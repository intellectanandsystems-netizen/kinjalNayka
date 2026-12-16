
fun main() {
    println("Enter Unit Consumed:")
    var unit: Int = Integer.valueOf(readln())

    var bill: Int = 0

    if (unit <= 100) {
        bill = unit * 2
    } else if (unit <= 200) {
        bill = (100 * 2) + ((unit - 100) * 3)
    } else {
        bill = (100 * 2) + (100 * 3) + ((unit - 200) * 5)
    }

    println("Unit Consumed: $unit")
    println("Total Electricity Bill: Rs. $bill")
}
