package se.roomready

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class InspectionDatabase(context: Context) :
    SQLiteOpenHelper(context.applicationContext, "roomready.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE inspections (
                id INTEGER PRIMARY KEY,
                room TEXT NOT NULL,
                checked_at INTEGER NOT NULL,
                display_status TEXT NOT NULL,
                sound_status TEXT NOT NULL,
                network_status TEXT NOT NULL
            )
            """.trimIndent()
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        // Version 1 is the initial schema.
    }

    fun save(inspection: Inspection) {
        val values = ContentValues().apply {
            put("room", inspection.room.name)
            put("checked_at", inspection.checkedAt)
            put("display_status", inspection.display.name)
            put("sound_status", inspection.sound.name)
            put("network_status", inspection.network.name)
        }
        writableDatabase.insertOrThrow("inspections", null, values)
    }

    fun forRoom(room: Room): List<Inspection> {
        val inspections = mutableListOf<Inspection>()
        readableDatabase.query(
            "inspections",
            arrayOf("checked_at", "display_status", "sound_status", "network_status"),
            "room = ?",
            arrayOf(room.name),
            null,
            null,
            "checked_at DESC, id DESC"
        ).use { cursor ->
            while (cursor.moveToNext()) {
                inspections.add(
                    Inspection(
                        room,
                        cursor.getLong(0),
                        CheckStatus.valueOf(cursor.getString(1)),
                        CheckStatus.valueOf(cursor.getString(2)),
                        CheckStatus.valueOf(cursor.getString(3))
                    )
                )
            }
        }
        return inspections
    }
}
