package com.shivansh.pojo

import java.util.Date

data class Listing(
    val id: String,
    val publisher: String,
    val title: String,
    val releaseDate: Date,
    val updatedDated: Date,
    val totalDownloads: Double,
    val description: String,
    val appSizeMB: Int,
    val tags: List<String>,
    val reviews: List<Review>
) {

    override fun equals(other: Any?): Boolean {
        if(other == this) return true
        if(other?.javaClass != javaClass) return false;
        other as Listing

        return other.id == this.id
    }

    override fun hashCode(): Int {
        return this.id.hashCode()
    }

}