package com.example.samplefeatures

fun main(){
    val fruits = listOf("Apple","Banana","Cherry")
    print(fruits[0])


    val color = mutableListOf("Yellow","Red","Blue")
    color.add("Black")
    print(color[3])
    color.removeAt(1)
    color.remove("Red")

    val  number = ArrayList<Int>()
    number.add(20)
    print(number[0])
}