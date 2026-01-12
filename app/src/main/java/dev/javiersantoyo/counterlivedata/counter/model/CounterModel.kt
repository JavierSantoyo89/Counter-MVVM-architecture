package dev.javiersantoyo.counterlivedata.counter.model

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit

class CounterModel(private val context: Context) {
    private val keyCounter = "_counter_"
    private val _sharePreferences: SharedPreferences =
        context.getSharedPreferences(
            "_counter_preferences_",
            Context.MODE_PRIVATE
        )

    fun getCurrentValue(): Int{
        val currentValue = _sharePreferences.getInt(keyCounter, 0)
        return currentValue
    }

    fun changeValue(newValue: Int): Int {
        val currentValue = getCurrentValue()
        val newCounterValue = currentValue + newValue
        _sharePreferences.edit { putInt(keyCounter, newCounterValue) }
        return newCounterValue

    }
}