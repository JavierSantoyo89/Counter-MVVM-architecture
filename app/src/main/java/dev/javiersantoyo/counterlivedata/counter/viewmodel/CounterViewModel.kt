package dev.javiersantoyo.counterlivedata.counter.viewmodel

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import dev.javiersantoyo.counterlivedata.counter.model.CounterModel

class CounterViewModel(context: Context) : ViewModel() {
    private val _counterModel = CounterModel(context)
    private val _counter = MutableLiveData(_counterModel.getCurrentValue())
    val counterValue: LiveData<Int> = _counter

    fun increment() {
        _counter.value = _counterModel.changeValue(1)
    }

    fun decrement() {
        _counter.value = _counterModel.changeValue(-1)

    }
}