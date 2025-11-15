package com.example.sirep.Service;

import com.example.sirep.Request.AtaRequest;
import com.example.sirep.Response.AtaAPIResponse;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface AtaAPIService {
    @POST("postAta.php")
    Call<AtaAPIResponse> postAta(@Body AtaRequest ataRequest);
}