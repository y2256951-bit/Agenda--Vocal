package com.example.agendavocal

import android.content.ContentResolver
import android.content.ContentValues
import android.content.Context
import android.provider.CalendarContract
import android.widget.Toast
import java.util.TimeZone

class CalendarRepository(private val context: Context) {

    private val resolver: ContentResolver = context.contentResolver

    private fun getPrimaryCalendarId(): Long? {
        val projection = arrayOf(
            CalendarContract.Calendars._ID,
            CalendarContract.Calendars.IS_PRIMARY
        )
        resolver.query(
            CalendarContract.Calendars.CONTENT_URI,
            projection,
            null, null,
            "${CalendarContract.Calendars.IS_PRIMARY} DESC"
        )?.use { cursor ->
            if (cursor.moveToFirst()) return cursor.getLong(0)
        }
        return null
    }

    fun insertEvent(
        title: String,
        description: String,
        startMillis: Long,
        endMillis: Long
    ): Boolean {
        val calendarId = getPrimaryCalendarId() ?: run {
            Toast.makeText(context, "Aucun calendrier disponible", Toast.LENGTH_LONG).show()
            return false
        }

        val values = ContentValues().apply {
            put(CalendarContract.Events.CALENDAR_ID, calendarId)
            put(CalendarContract.Events.TITLE, title)
            put(CalendarContract.Events.DESCRIPTION, description)
            put(CalendarContract.Events.DTSTART, startMillis)
            put(CalendarContract.Events.DTEND, endMillis)
            put(CalendarContract.Events.EVENT_TIMEZONE, TimeZone.getDefault().id)
        }

        return try {
            resolver.insert(CalendarContract.Events.CONTENT_URI, values)
            Toast.makeText(context, "Rendez-vous enregistré ✅", Toast.LENGTH_SHORT).show()
            true
        } catch (e: Exception) {
            Toast.makeText(context, "Erreur : ${e.message}", Toast.LENGTH_LONG).show()
            false
        }
    }
}
