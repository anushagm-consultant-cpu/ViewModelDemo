package com.example.viewmodeldemo

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import kotlin.random.Random

class ViewModelClass : ViewModel(){

 private var _myRandomNum= MutableLiveData<String>()

    //External "Get" logic: Public Read-only livedata
    val myRandomNum: LiveData<String> get() = _myRandomNum



    fun createNum(){
        Log.d("ViewModel","Create new number")
        val random = Random.nextInt(1,100)

        // This is the "SETTER" in LiveData
        _myRandomNum.value = "$random"

        }
    }


