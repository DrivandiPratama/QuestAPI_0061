package com.example.myapplication.apiservice

import com.example.myapplication.modeldata.DataSiswa
import okhttp3.ResponseBody
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT

interface ServiceApiSiswa {

    @GET("bacateman.php")
    suspend fun getSiswa(): List<DataSiswa>

    @POST("insertTM.php")
    suspend fun postSiswa(
        @Body dataSiswa: DataSiswa
    ): Response<ResponseBody>

    @PUT("updatetm.php")
    suspend fun editSiswa(
        @Body dataSiswa: DataSiswa
    ): Response<ResponseBody>

    @DELETE("deleteTM.php")
    suspend fun deleteSiswa(
        @Body dataSiswa: DataSiswa
    ): Response<ResponseBody>
}