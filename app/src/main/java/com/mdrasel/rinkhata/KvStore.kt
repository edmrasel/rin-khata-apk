package com.mdrasel.rinkhata

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class KvStore(context: Context) : SQLiteOpenHelper(
    context.applicationContext,
    DB_NAME,
    null,
    DB_VERSION
) {
    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            "CREATE TABLE IF NOT EXISTS kv_store (" +
                "key TEXT PRIMARY KEY NOT NULL, " +
                "value TEXT NOT NULL" +
                ")"
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        onCreate(db)
    }

    @Synchronized
    fun get(key: String): String? {
        readableDatabase.query(
            TABLE,
            arrayOf("value"),
            "key = ?",
            arrayOf(key),
            null,
            null,
            null
        ).use { cursor ->
            return if (cursor.moveToFirst()) cursor.getString(0) else null
        }
    }

    @Synchronized
    fun put(key: String, value: String): Boolean {
        val values = ContentValues().apply {
            put("key", key)
            put("value", value)
        }
        val rowId = writableDatabase.insertWithOnConflict(
            TABLE,
            null,
            values,
            SQLiteDatabase.CONFLICT_REPLACE
        )
        return rowId != -1L
    }

    @Synchronized
    fun remove(key: String): Boolean {
        writableDatabase.delete(TABLE, "key = ?", arrayOf(key))
        return true
    }

    companion object {
        private const val DB_NAME = "rin_khata.db"
        private const val DB_VERSION = 1
        private const val TABLE = "kv_store"
    }
}
