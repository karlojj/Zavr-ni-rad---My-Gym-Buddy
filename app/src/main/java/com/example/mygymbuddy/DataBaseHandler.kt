package com.example.mygymbuddy

import android.annotation.SuppressLint
import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHandler(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "numbers_database"
        private const val DATABASE_VERSION = 1
        private const val TABLE_NAME = "numbers"
        private const val COLUMN_ID = "id"
        private const val COLUMN_NUMBER = "number"
        private const val COLUMN_DATE = "date"
    }

    override fun onCreate(db: SQLiteDatabase?) {
        val createTable =
            "CREATE TABLE $TABLE_NAME ($COLUMN_ID INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "$COLUMN_NUMBER INTEGER, $COLUMN_DATE TEXT)"
        db?.execSQL(createTable)
    }

    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {
        db?.execSQL("DROP TABLE IF EXISTS $TABLE_NAME")
        onCreate(db)
    }

    fun addNumber(number: Number): Boolean {
        val db = this.writableDatabase
        val contentValues = ContentValues()
        contentValues.put(COLUMN_NUMBER, number.number)
        contentValues.put(COLUMN_DATE, number.date)
        val result = db.insert(TABLE_NAME, null, contentValues)
        db.close()
        return result != (-1).toLong()
    }

    @SuppressLint("Range")
    fun getNumbers(): List<Number> {
        val numbers = mutableListOf<Number>()
        val db = this.readableDatabase
        val cursor: Cursor = db.rawQuery("SELECT * FROM $TABLE_NAME", null)
        if (cursor.moveToFirst()) {
            do {
                val number = cursor.getInt(cursor.getColumnIndex(COLUMN_NUMBER))
                val date = cursor.getString(cursor.getColumnIndex(COLUMN_DATE))
                numbers.add(Number(number, date))
            } while (cursor.moveToNext())
        }
        cursor.close()
        db.close()
        return numbers
    }
}