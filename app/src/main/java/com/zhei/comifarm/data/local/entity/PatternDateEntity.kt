package com.zhei.comifarm.data.local.entity
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity("pattern_date")
data class PatternDateEntity (
    @PrimaryKey val pattern: String = ""
)