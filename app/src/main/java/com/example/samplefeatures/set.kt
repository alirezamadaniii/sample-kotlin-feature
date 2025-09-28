package com.example.samplefeatures

fun main(){
    val number = setOf(1,1,1,1,1,2,2,2,3,6,6,6,8)
    print(number)

    val numberMutable = mutableSetOf(1,1,1,1,1,2,2,2,3,6,6,6,8)
    print(number)


    val numberLinked = linkedSetOf(1,1,1,1,1,2,2,2,3,6,6,6,8)
    print(number)


    val numberHash = hashSetOf(1,1,1,1,1,2,2,2,3,6,6,6,8)
    print(number)

}