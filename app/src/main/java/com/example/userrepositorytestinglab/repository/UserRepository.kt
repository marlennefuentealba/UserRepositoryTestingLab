package com.example.userrepositorytestinglab.repository

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.testing.userrepositorylab.database.UserDao
import com.testing.userrepositorylab.model.User
import com.testing.userrepositorylab.network.ApiService
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class UserRepository(
    private val apiService: ApiService,
    private val userDao: UserDao
) {

    fun getUsers(): LiveData<List<User>?> {

        val usersLiveData = MutableLiveData<List<User>?>()

        CoroutineScope(Dispatchers.IO).launch {

            try {

                val users = apiService.getUsers()

                userDao.insertUsers(users)

                usersLiveData.postValue(users)

            } catch (e: Exception) {

                usersLiveData.postValue(null)

            }

        }

        return usersLiveData
    }
}