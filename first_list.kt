

fun main(){ 

    val theList = listOf("one","two","three","four")
    println(theList)
    val thMutableList=mutableListOf("one","two","three","four")
    println(thMutableList)
    thMutableList.add("five")
    println(thMutableList)

//Method1
for (i in theList.indices){
    println(theList)
}

//Method2

val itr=theList.listIterator()
while (itr.hasNext()){
    println(itr.next())
}
theList.forEach{println(it)}

}