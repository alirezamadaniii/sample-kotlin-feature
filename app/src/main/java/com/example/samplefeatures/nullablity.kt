package com.example.samplefeatures

fun main(){
    var name = "Alireza"
//    name = null //Error

    var lastname : String? = "Madani"
//    lastname = null //Ok

    val temp = lastname?.length
    print(temp)


    val length = lastname?.length ?: 0
    print(length)



    val notNull = lastname!!.length
    print(temp)


    lastname?.let {
        print(it)
    }

    val obj: Any = "Alireza"
    val str: String? = obj as? String
    println(str) // "Alireza"

}