package com.dakshesh.portfolio.model

data class Product(
    val id: Int,
    val name: String,
    val tagline: String,
    val description: String,
    val url: String,
    val category: String,
    val users: String,
    val colorRes: Int,
    val initial: String
)

data class Project(
    val id: Int,
    val name: String,
    val type: String,
    val description: String,
    val mainUrl: String,
    val websiteUrl: String?,
    val colorRes: Int,
    val initial: String,
    val icon: String
)

data class Skill(
    val name: String,
    val category: String
)
