package com.example.samplefeatures

fun main() {
    val tempArray = arrayOf(1,2,3,4,5)
    print(tempArray[4])

    //Primitive Array
    val primitiveArray = intArrayOf(5,6,8,9,7)
    primitiveArray.forEach { print(it) }

    val result = primitiveArray.map { it*5 }
    print(result)

    val filter = primitiveArray.filter { it>7 }
    print(filter)

    print(primitiveArray.contains(5))

    print(primitiveArray.joinToString (","))




}
