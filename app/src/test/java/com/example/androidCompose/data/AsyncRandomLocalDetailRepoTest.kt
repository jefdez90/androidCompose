package com.example.androidCompose.data

import kotlinx.coroutines.runBlocking
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class AsyncRandomLocalDetailRepoTest {

    @Test
    fun `getDetailList returns a list of details`() = runBlocking {
        val repo = AsyncRandomLocalDetailRepo()
        val detailList = repo.getDetailList()
        assertTrue(detailList.size <= repo.ids.size)
        detailList.forEach { detail ->
            assertTrue(repo.ids.contains(detail.id))
            assertEquals("Detail ${detail.id}", detail.detail)
        }
    }
}