package com.debi.bikeshop.core.common


import androidx.annotation.StringRes


sealed class UiText {


    data class Dynamic(
        val value: String
    ) : UiText()



    data class Resource(
        @StringRes
        val id: Int
    ) : UiText()



    fun asString(): String {

        return when(this) {

            is Dynamic ->
                value


            is Resource ->
                id.toString()

        }

    }

}