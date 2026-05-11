package com.example.oralscan.network

import retrofit2.Response
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.POST

interface ApiService {

    @FormUrlEncoded
    @POST("login.php")
    suspend fun login(
        @Field("worker_id") workerId: String,
        @Field("password") password: String
    ): Response<LoginResponse>

    @FormUrlEncoded
    @POST("save_patient.php")
    suspend fun savePatient(
        @Field("patient_id") patientId: String,
        @Field("first_name") firstName: String,
        @Field("last_name") lastName: String,
        @Field("age") age: String,
        @Field("gender") gender: String,
        @Field("contact") contact: String,
        @Field("place") place: String,
        @Field("medical_history") medicalHistory: String,
        @Field("tobacco") tobacco: String,
        @Field("smoking") smoking: String,
        @Field("alcohol") alcohol: String,
        @Field("paan") paan: String,
        @Field("gutkha") gutkha: String
    ): Response<BasicResponse>

    @FormUrlEncoded
    @POST("save_result.php")
    suspend fun saveResult(
        @Field("patient_id") patientId: String,
        @Field("risk_level") riskLevel: String,
        @Field("confidence") confidence: Float,
        @Field("recommendation") recommendation: String
    ): Response<BasicResponse>
}

data class LoginResponse(
    val status: String,
    val message: String,
    val worker_id: String? = null,
    val name: String? = null
)

data class BasicResponse(
    val status: String,
    val message: String
)