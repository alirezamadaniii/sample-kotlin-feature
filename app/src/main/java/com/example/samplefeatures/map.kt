package com.example.samplefeatures

fun main(){
    val user = mutableMapOf(
        "id" to 100,
        "name" to "Alireza",
        "job" to "developer"
    )
    print(user["name"])

    user["id"] = 101
    user["name"] = "Alireza"

    user.remove("id")

    println(user.containsKey("name")) // true

    println(user.containsValue("Alireza")) // true
}