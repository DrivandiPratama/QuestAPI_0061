package com.example.myapplication.repositori

import com.example.myapplication.apiservice.ServiceApiSiswa
import com.example.myapplication.modeldata.DataSiswa
import retrofit2.Response
import okhttp3.ResponseBody

interface RepositoryDataSiswa {

    suspend fun getDataSiswa(): List<DataSiswa>

    suspend fun postDataSiswa(
        dataSiswa: DataSiswa
    ): Response<ResponseBody>

    suspend fun  getSatuDataSiswa(id: Int): DataSiswa

    suspend fun editSatuSiswa(id: Int, dataSiswa: DataSiswa): retrofit2.Response<Void>

    suspend fun hapusSatuSiswa(id: Int): retrofit2.Response<Void>
}

class JaringanRepositoryDataSiswa(
    private val serviceApiSiswa: ServiceApiSiswa
) : RepositoryDataSiswa {

    override suspend fun getDataSiswa(): List<DataSiswa> =
        serviceApiSiswa.getSiswa()

    override suspend fun postDataSiswa(
        dataSiswa: DataSiswa
    ): Response<ResponseBody> =
        serviceApiSiswa.postSiswa(dataSiswa)

    override suspend fun  getSatuDataSiswa(
        id: Int
    ): DataSiswa =
        serviceApiSiswa.getSatuSiswa(id)

    override suspend fun editSatuSiswa(
        id: Int, dataSiswa: DataSiswa
    ): retrofit2.Response<Void> =
        serviceApiSiswa.editSiswa(id, dataSiswa)

    override suspend fun hapusSatuSiswa(
        id: Int
    ): retrofit2.Response<Void> =
        serviceApiSiswa.hapusSatuSiswa(id)
}