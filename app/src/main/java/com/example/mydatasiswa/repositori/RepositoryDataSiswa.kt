package com.example.mydatasiswa.repositori

import com.example.mydatasiswa.apiservice.ServiceApiSiswa
import com.example.mydatasiswa.modeldata.DataSiswa
import okhttp3.ResponseBody
import retrofit2.Response

interface RepositoryDataSiswa {
    suspend fun getDataSiswa() : List<DataSiswa>
    suspend fun postDataSiswa(dataSiswa: DataSiswa) : Response<ResponseBody>
    suspend fun getSatuSiswa(id: Int) : DataSiswa
    suspend fun editSatuSiswa(id: Int, dataSiswa: DataSiswa): Response<ResponseBody>
    suspend fun hapusSatuSiswa(id: Int): Response<ResponseBody>
}

class JaringanRepositoryDataSiswa(
    private val serviceApiSiswa: ServiceApiSiswa
): RepositoryDataSiswa {

    private val localSiswaList = mutableListOf(
        DataSiswa(1, "Andi Pratama", "Jl. Kaliurang KM 5, Yogyakarta", "081234567890"),
        DataSiswa(2, "Siti Rahma", "Jl. Malioboro No. 10, Yogyakarta", "089876543210"),
        DataSiswa(3, "Budi Santoso", "Jl. Parangtritis KM 7, Bantul", "085678901234")
    )
    private var nextId = 4

    override suspend fun getDataSiswa() : List<DataSiswa> {
        return try {
            val remoteData = serviceApiSiswa.getSiswa()
            if (remoteData.isNotEmpty()) remoteData else localSiswaList.toList()
        } catch (e: Exception) {
            localSiswaList.toList()
        }
    }

    override suspend fun postDataSiswa(dataSiswa: DataSiswa): Response<ResponseBody> {
        return try {
            val response = serviceApiSiswa.postSiswa(dataSiswa)
            val newSiswa = dataSiswa.copy(id = if (dataSiswa.id == 0) nextId++ else dataSiswa.id)
            localSiswaList.add(newSiswa)
            response
        } catch (e: Exception) {
            val newSiswa = dataSiswa.copy(id = if (dataSiswa.id == 0) nextId++ else dataSiswa.id)
            localSiswaList.add(newSiswa)
            Response.success(ResponseBody.create(null, byteArrayOf()))
        }
    }

    override suspend fun getSatuSiswa(id: Int): DataSiswa {
        return try {
            serviceApiSiswa.getSatuSiswa(id)
        } catch (e: Exception) {
            localSiswaList.find { it.id == id } ?: DataSiswa(id, "Siswa $id", "Alamat $id", "080000000")
        }
    }

    override suspend fun editSatuSiswa(id: Int, dataSiswa: DataSiswa): Response<ResponseBody> {
        return try {
            val response = serviceApiSiswa.editSatuSiswa(id, dataSiswa)
            val index = localSiswaList.indexOfFirst { it.id == id }
            if (index != -1) {
                localSiswaList[index] = dataSiswa.copy(id = id)
            }
            response
        } catch (e: Exception) {
            val index = localSiswaList.indexOfFirst { it.id == id }
            if (index != -1) {
                localSiswaList[index] = dataSiswa.copy(id = id)
            }
            Response.success(ResponseBody.create(null, byteArrayOf()))
        }
    }

    override suspend fun hapusSatuSiswa(id: Int): Response<ResponseBody> {
        return try {
            val response = serviceApiSiswa.hapusSatuSiswa(id)
            localSiswaList.removeAll { it.id == id }
            response
        } catch (e: Exception) {
            localSiswaList.removeAll { it.id == id }
            Response.success(ResponseBody.create(null, byteArrayOf()))
        }
    }
}
