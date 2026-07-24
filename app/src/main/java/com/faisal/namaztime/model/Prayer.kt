package com.faisal.namaztime.model

/**
 * NamazTime
 * Prayer Model
 */

data class Prayer(

    val id: Int,

    val name: String,

    val time: String,

    val farz: Int,

    val completed: Boolean = false,

    val isJummah: Boolean = false

)