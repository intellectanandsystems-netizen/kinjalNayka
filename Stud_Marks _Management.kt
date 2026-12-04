fun main() {
    println("Enter Marks of First Subject")
    var firstmarks: Int = Integer.valueOf(readln())

    println("Enter Marks of Second Subject")
    var secondmarks: Int = Integer.valueOf(readln())

    println("Enter Marks of Third Subject")
    var thirdmarks: Int = Integer.valueOf(readln())

    println("Enter Marks of Fourth Subject")
    var fourthmarks: Int = Integer.valueOf(readln())

    println("Enter Marks of Fifth Subject")
    var fifthmarks: Int = Integer.valueOf(readln())

    println("Marks of First Subject = $firstmarks \n Marks of Second Subject = $secondmarks \n Marks of Third Subject = $thirdmarks \n Marks of Fourth Subject = $fourthmarks \n Marks of Fifth Subject = $fifthmarks")

    var average = firstmarks + secondmarks + thirdmarks + fourthmarks + fifthmarks / 5
    println("$average")

    if (firstmarks > secondmarks && firstmarks > thirdmarks && firstmarks > fourthmarks && firstmarks > fifthmarks)
        println("Highest Marks is $firstmarks")
    else if (secondmarks > thirdmarks && secondmarks > fourthmarks && secondmarks > fifthmarks)
        println("Highest Marks is $secondmarks")
    else if (thirdmarks > fourthmarks && thirdmarks > fifthmarks)
        println("Highest Marks is $thirdmarks")
    else if (fourthmarks > fifthmarks)
        println("Highest Marks is $fourthmarks")
    else
        println("Highest Marks is $fifthmarks")

    if (firstmarks < secondmarks && firstmarks < thirdmarks && firstmarks < fourthmarks && firstmarks < fifthmarks)
        println("Lowest Marks is $firstmarks")
    else if (secondmarks < thirdmarks && secondmarks < fourthmarks && secondmarks < fifthmarks)
        println("Lowest Marks is $secondmarks")
    else if (thirdmarks < fourthmarks && thirdmarks < fifthmarks)
        println("Lowest Marks is $thirdmarks")
    else if (fourthmarks < fifthmarks)
        println("Lowest Marks is $fourthmarks")
    else
        println("Lowest Marks is $fifthmarks")

    if (firstmarks < 35)
        println("Fail")
    else if (secondmarks < 35)
        println("Fail")
    else if (thirdmarks < 35)
        println("Fail")
    else if (fourthmarks < 35)
        println("Fail")
    else if (fifthmarks < 35)
        println("Fail")
    else
        println("Pass")
}