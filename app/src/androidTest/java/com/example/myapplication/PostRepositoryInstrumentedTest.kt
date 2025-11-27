package com.example.myapplication

import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.myapplication.repository.PostRepository
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith


@RunWith(AndroidJUnit4::class)
class PostRepositoryInstrumentedTest {

    @Test
    fun test_real_api_response() = runBlocking {
        val repo = PostRepository()

        val posts = repo.getPosts()

        assertTrue(posts.isNotEmpty())

        assertNotNull(posts.first().title)
    }
}