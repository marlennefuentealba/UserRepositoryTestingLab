package com.example.userrepositorytestinglab

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import androidx.lifecycle.Observer
import com.example.userrepositorytestinglab.repository.UserRepository
import com.testing.userrepositorylab.database.UserDao
import com.testing.userrepositorylab.model.User
import com.testing.userrepositorylab.network.ApiService
import kotlinx.coroutines.runBlocking
import okhttp3.mockwebserver.MockWebServer
import org.junit.*
import org.mockito.Mockito
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit

class UserRepositoryTest {

    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    private lateinit var repository: UserRepository
    private lateinit var mockUserDao: UserDao
    private lateinit var mockApiService: ApiService
    private lateinit var mockWebServer: MockWebServer

    @Before
    fun setup() {
        mockUserDao = Mockito.mock(UserDao::class.java)
        mockApiService = Mockito.mock(ApiService::class.java)
        mockWebServer = MockWebServer()

        repository = UserRepository(mockApiService, mockUserDao)
    }

    @After
    fun tearDown() {
        mockWebServer.shutdown()
    }

    @Test
    fun getUsers_ApiError_NoDataStored() = runBlocking {

        val resultLiveData = repository.getUsers()

        val latch = CountDownLatch(1)
        var emittedData: List<User>? = null

        val observer = Observer<List<User>?> {
            emittedData = it
            latch.countDown()
        }

        resultLiveData.observeForever(observer)

        latch.await(2, TimeUnit.SECONDS)

        Mockito.verify(mockUserDao, Mockito.never())
            .insertUsers(Mockito.anyList())

        Assert.assertNull(emittedData)
    }
}