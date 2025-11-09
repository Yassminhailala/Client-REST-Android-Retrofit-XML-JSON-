package com.projet.restclient.repository;

import com.projet.restclient.api.CompteService;
import com.projet.restclient.entities.Compte;
import com.projet.restclient.entities.CompteList;
import com.projet.restclient.config.RetrofitClient;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CompteRepository {
    private CompteService serviceCompte;
    private String format;

    public CompteRepository(String typeConverter) {
        serviceCompte = RetrofitClient.getClient(typeConverter).create(CompteService.class);
        this.format = typeConverter;
    }

    public void chargerTousComptes(Callback<List<Compte>> callback) {
        if ("JSON".equals(format)) {
            Call<List<Compte>> appel = serviceCompte.obtenirListeComptesJson();
            appel.enqueue(callback);
        } else {
            Call<CompteList> appel = serviceCompte.obtenirListeComptesXml();
            appel.enqueue(new Callback<CompteList>() {
                @Override
                public void onResponse(Call<CompteList> appel, Response<CompteList> reponse) {
                    if (reponse.isSuccessful() && reponse.body() != null) {
                        List<Compte> comptes = reponse.body().getComptes();
                        callback.onResponse(null, Response.success(comptes));
                    }
                }

                @Override
                public void onFailure(Call<CompteList> appel, Throwable t) {
                    // Gestion des erreurs
                }
            });
        }
    }

    public void chargerCompteParId(Long id, Callback<Compte> callback) {
        Call<Compte> appel = serviceCompte.obtenirCompteParId(id);
        appel.enqueue(callback);
    }

    public void ajouterCompte(Compte compte, Callback<Compte> callback) {
        Call<Compte> appel = serviceCompte.creerNouveauCompte(compte);
        appel.enqueue(callback);
    }

    public void modifierCompte(Long id, Compte compte, Callback<Compte> callback) {
        Call<Compte> appel = serviceCompte.mettreAJourCompte(id, compte);
        appel.enqueue(callback);
    }

    public void supprimerCompte(Long id, Callback<Void> callback) {
        Call<Void> appel = serviceCompte.supprimerCompte(id);
        appel.enqueue(callback);
    }
}