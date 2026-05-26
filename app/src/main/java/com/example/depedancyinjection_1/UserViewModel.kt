package com.example.depedancyinjection_1

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.collections.emptyList

@HiltViewModel
class UserViewModel @Inject constructor(val usersRepository: UserRepository) : ViewModel() {
    private val _users = MutableStateFlow<List<UserDataClass>>(emptyList())
    val users: StateFlow<List<UserDataClass>> = _users

    private val _userId = MutableStateFlow<List<UserDataClass>>(emptyList())

    val userId : StateFlow<List<UserDataClass>> = _userId

    init {
        fetchUsers()
    }

    fun fetchUsers() {
        viewModelScope.launch {
            _users.value = usersRepository.getUsers()
        }
    }

    fun fetchUserID(postId : Int) {
        viewModelScope.launch {
            _users.value = listOf(usersRepository.getID(postId))
        }
    }

}
