package com.example.countermvvm

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

class CounterViewModel() : ViewModel(){
    private val _reposetory: CounterReposetory = CounterReposetory()
    private val _counter = mutableStateOf(_reposetory.getCounter().count)
    //Expose the count as an immutable state
    val counter: MutableState<Int> = _counter

    fun increment() {
        _reposetory.incrementCounter()
        _counter.value = _reposetory.getCounter().count
    }

    fun decrement() {
        _reposetory.decrementCounter()
        _counter.value = _reposetory.getCounter().count
    }
}