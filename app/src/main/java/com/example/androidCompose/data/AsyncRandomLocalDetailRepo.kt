package com.example.androidCompose.data

import com.example.androidCompose.detail.Detail
import com.example.androidCompose.detail.DetailRepo
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.supervisorScope
import kotlin.random.Random

class AsyncRandomLocalDetailRepo : DetailRepo {

    val ids = listOf("1", "2", "3", "4", "5")


    override suspend fun getDetailList(): List<Detail> {
        return supervisorScope {
            ids.map { id ->
                async {
                    runCatching {
                        getDetail(id)
                    }
                }
            }.awaitAll().mapNotNull { it.getOrNull() }
        }
    }

    private fun getDetail(id: String) : Detail{
        if (Random.nextBoolean()) {
            throw Exception("Random exception")
        }
        return Detail(id, "Detail $id")
    }
}