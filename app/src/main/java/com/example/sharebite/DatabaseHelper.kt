package com.example.sharebite

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {
    companion object {
        private const val DATABASE_NAME = "sharebite.db"
        private const val DATABASE_VERSION = 1
        const val TABLE_COUSTOMERS = "customer"
        const val COLUMN_CID = "cid"
        const val COLUMN_CNAME = "cname"
        const val COLUMN_CITY = "city"
    }

    override fun onCreate(db: SQLiteDatabase?) {
        val createtablequery = ("CREATE TABLE " + TABLE_COUSTOMERS + " ("
                + COLUMN_CID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COLUMN_CNAME + " TEXT NOT NULL, "
                + COLUMN_CITY + " TEXT NOT NULL)")
        db?.execSQL(createtablequery)
        insertSampleData(db)
    }

    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {
        db?.execSQL("DROP TABLE IF EXISTS $TABLE_COUSTOMERS")
        onCreate(db)
    }

    private fun insertSampleData(db: SQLiteDatabase?) {
        val sampleCustomers = listOf(
            ContentValues().apply {
                put(COLUMN_CNAME, "Shreya Patel")
                put(COLUMN_CITY, "Surat")
            },
            ContentValues().apply {
                put(COLUMN_CNAME, "Nirali Shah")
                put(COLUMN_CITY, "Surat")
            },
            ContentValues().apply {
                put(COLUMN_CNAME, "Titiksha Damanaia")
                put(COLUMN_CITY, "Mumbai")
            }
        )
        for (cv in sampleCustomers) {
            db?.insert(TABLE_COUSTOMERS, null, cv)
        }
    }

    fun insertCustomer(cname: String, city: String): Long {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(COLUMN_CNAME, cname)
            put(COLUMN_CITY, city)
        }
        val result = db.insert(TABLE_COUSTOMERS, null, values)
        db.close()
        return result
    }

    fun updateCustomer(cid: Int, cname: String, city: String): Int {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(COLUMN_CNAME, cname)
            put(COLUMN_CITY, city)
        }
        val rowsAffected = db.update(TABLE_COUSTOMERS, values, "$COLUMN_CID = ?", arrayOf(cid.toString()))
        db.close()
        return rowsAffected
    }

    fun deleteCustomer(cid: Int): Int {
        val db = writableDatabase
        val rowsDeleted = db.delete(TABLE_COUSTOMERS, "$COLUMN_CID = ?", arrayOf(cid.toString()))
        db.close()
        return rowsDeleted
    }

    fun getAllCustomers(): List<Customer> {
        val customerList = mutableListOf<Customer>()
        val selectQuery = "SELECT * FROM $TABLE_COUSTOMERS ORDER BY $COLUMN_CID DESC"
        val db = readableDatabase
        val cursor = db.rawQuery(selectQuery, null)

        if (cursor.moveToFirst()) {
            val idIndex = cursor.getColumnIndexOrThrow(COLUMN_CID)
            val nameIndex = cursor.getColumnIndexOrThrow(COLUMN_CNAME)
            val cityIndex = cursor.getColumnIndexOrThrow(COLUMN_CITY)

            do {
                val cid = cursor.getInt(idIndex)
                val cname = cursor.getString(nameIndex)
                val city = cursor.getString(cityIndex)
                customerList.add(Customer(cid, cname, city))
            } while (cursor.moveToNext())
        }
        cursor.close()
        db.close()
        return customerList
    }
}