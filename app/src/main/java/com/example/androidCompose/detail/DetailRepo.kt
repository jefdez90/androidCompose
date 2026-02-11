package com.example.androidCompose.detail

interface DetailRepo {

    suspend fun getDetailList(): List<Detail>
}