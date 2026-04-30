package com.example.viewmodeldemo

import android.util.Log
import androidx.lifecycle.ViewModel
import kotlin.random.Random

class ViewModelClass : ViewModel(){

 private var MyRandomNum : String?=null

    fun getNum(): String?{
        Log.d("ViewModel","Get Number")
        if(MyRandomNum == null){
            createNum()
        }
       return MyRandomNum
    }

    fun createNum(){
        Log.d("ViewModel","Create new number")
        val random = Random.nextInt(1,10)
        MyRandomNum ="Number is $random"

        }
    }


