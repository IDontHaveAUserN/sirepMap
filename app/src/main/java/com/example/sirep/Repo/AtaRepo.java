package com.example.sirep.Repo;

import android.util.Log;

import com.example.sirep.DAO.AtaDAO;
import com.example.sirep.Model.AtaModel;
import com.example.sirep.Request.AtaRequest;
import com.example.sirep.Response.AtaAPIResponse;
import com.example.sirep.Service.AtaAPIService;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AtaRepo {
    private static final String TAG = "AtaRepo";
    private AtaAPIService ataAPIService;
    private AtaDAO ataDAO;

    public AtaRepo(AtaAPIService ataAPIService, AtaDAO ataDAO) {
        this.ataAPIService = ataAPIService;
        this.ataDAO = ataDAO;
    }

    public void salvarAtaNoServidor(AtaRequest ataRequest, AtaCallback callback) {
        Log.d(TAG, "Iniciando salvamento da ATA no servidor...");
        Log.d(TAG, "Dados: " + ataRequest.toString());

        // Verificar se o serviço está inicializado
        if (ataAPIService == null) {
            Log.e(TAG, "AtaAPIService é null!");
            callback.onError("Serviço não inicializado");
            return;
        }

        try {
            // Primeiro tenta salvar apenas no servidor (sem Room por enquanto)
            Call<AtaAPIResponse> call = ataAPIService.postAta(ataRequest);

            call.enqueue(new Callback<AtaAPIResponse>() {
                @Override
                public void onResponse(Call<AtaAPIResponse> call, Response<AtaAPIResponse> response) {
                    Log.d(TAG, "Resposta recebida - Código: " + response.code());

                    if (response.isSuccessful() && response.body() != null) {
                        AtaAPIResponse apiResponse = response.body();
                        Log.d(TAG, "Resposta do servidor - Status: " + apiResponse.estatuto + ", Mensagem: " + apiResponse.mensagem);

                        if ("success".equals(apiResponse.estatuto)) {
                            // Se sucesso no servidor, salva localmente
                            salvarLocalmente(ataRequest, apiResponse); // Pass the response here
                            callback.onSuccess(apiResponse);
                        } else {
                            Log.e(TAG, "Erro do servidor: " + apiResponse.mensagem);
                            callback.onError(apiResponse.mensagem);
                        }
                    } else {
                        String errorMsg = "Erro na resposta - Código: " + response.code() + ", Mensagem: " + response.message();
                        Log.e(TAG, errorMsg);
                        callback.onError(errorMsg);
                    }
                }

                @Override
                public void onFailure(Call<AtaAPIResponse> call, Throwable t) {
                    String errorMsg = "Falha de rede: " + t.getMessage();
                    Log.e(TAG, errorMsg);
                    t.printStackTrace();
                    callback.onError(errorMsg);
                }
            });
        } catch (Exception e) {
            Log.e(TAG, "Exceção ao enviar ATA: " + e.getMessage(), e);
            callback.onError("Exceção: " + e.getMessage());
        }
    }

    private void salvarLocalmente(AtaRequest request, AtaAPIResponse serverResponse) {
        try {
            AtaModel ataModel = converterRequestParaModel(request, serverResponse);
            long localId = ataDAO.inserir(ataModel);
            Log.d(TAG, "ATA salva localmente com ID: " + localId);

            // If server returned an ata_id, mark as synced
            if (serverResponse.ata_id > 0) {
                ataDAO.marcarComoSincronizado((int) localId, String.valueOf(serverResponse.ata_id));
            }
        } catch (Exception e) {
            Log.e(TAG, "Erro ao salvar localmente: " + e.getMessage());
        }
    }

    private AtaModel converterRequestParaModel(AtaRequest request, AtaAPIResponse serverResponse) {
        AtaModel ataModel = new AtaModel();
        ataModel.mesa_id = request.mesa_id;
        ataModel.ata_tipo = request.ata_tipo;
        ataModel.ata_nb_valido = request.ata_nb_valido;
        ataModel.ata_nb_nulo = request.ata_nb_nulo;
        ataModel.ata_nb_branco = request.ata_nb_branco;
        ataModel.ata_nb_protesto = request.ata_nb_protesto;
        ataModel.ata_nb_abstencao = request.ata_nb_abstencao;
        ataModel.ata_nb_votantes = request.ata_nb_votantes;
        ataModel.ata_estado = request.ata_estado;
        ataModel.isSynced = true;
        ataModel.serverId = serverResponse.ata_id > 0 ? String.valueOf(serverResponse.ata_id) : "";

        return ataModel;
    }

    public interface AtaCallback {
        void onSuccess(AtaAPIResponse response);
        void onError(String errorMessage);
    }
}