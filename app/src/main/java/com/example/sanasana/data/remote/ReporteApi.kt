package com.example.sanasana.data.remote

import com.example.sanasana.model.NuevoReporte
import com.example.sanasana.model.Reporte
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ReporteApi {

    @GET("posts")
    suspend fun obtenerReportes(): List<Reporte>

    @POST("posts")
    suspend fun enviarReporte(
        @Body reporte: NuevoReporte
    ): Reporte
}