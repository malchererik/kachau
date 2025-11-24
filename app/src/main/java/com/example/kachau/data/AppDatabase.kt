package com.example.kachau.data

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase

// 1. A TABELA (Entity) - Define como é o usuário no banco
@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nome: String,
    val email: String,
    val senha: String // Na vida real criptografamos, mas pra faculdade ok
)

// 2. O DAO (Data Access Object) - Os comandos SQL
@Dao
interface UserDao {
    // Tenta achar um usuário pelo email
    @Query("SELECT * FROM users WHERE email = :email LIMIT 1")
    suspend fun getUserByEmail(email: String): UserEntity?

    // Salva um novo usuário
    @Insert
    suspend fun insertUser(user: UserEntity)
}

// 3. O BANCO DE DADOS (Database) - O arquivo físico
@Database(entities = [UserEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "kachau_database" // Nome do arquivo do banco
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}