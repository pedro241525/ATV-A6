package com.example.a6pedro.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.a6pedro.model.User

@Dao
interface UserDao {
    @Query("SELECT * FROM users")
    suspend fun getAll(): List<User>

    @Insert
    suspend fun insert(user: User)
}
