package com.example.retrofit

import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewmodel.initializer
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.retrofit.ui.theme.data.RetrofitExampleRepository
import com.example.retrofit.ui.theme.network.RetrofitExampleData
import kotlinx.coroutines.launch
import okio.IOException

class RetrofitExampleViewmodel(
    private val retrofitExampleRepository: RetrofitExampleRepository
): ViewModel() {

    var uiState : RetrofitExampleUIState by  mutableStateOf(RetrofitExampleUIState.Loading("Loading"))



    fun getPost(){
        viewModelScope.launch {
            try {
                uiState = RetrofitExampleUIState.Success(
                    retrofitExampleRepository.getPost()
                )
            }
            catch (e: IOException){
                uiState = RetrofitExampleUIState.Error(
                    "Error"
                )
            }

        }
    }
    init {

        getPost()
    }
    companion object{
        val factory : ViewModelProvider.Factory = viewModelFactory{
            initializer {
                val application = (this[APPLICATION_KEY] as RetrofitApplication)
                val retrofitExampleRepository  = application.container.retrofitExampleRepository
                RetrofitExampleViewmodel(retrofitExampleRepository)

            }


        }
    }

    sealed interface RetrofitExampleUIState{
        data class Success(val post :List<RetrofitExampleData>) : RetrofitExampleUIState
        data class Error(val msg : String) : RetrofitExampleUIState
        data class Loading(val msg : String) : RetrofitExampleUIState

    }
}