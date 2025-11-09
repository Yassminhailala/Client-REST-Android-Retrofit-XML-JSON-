package com.projet.restclient.api;

import com.projet.restclient.entities.Compte;
import com.projet.restclient.entities.CompteList;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;

public interface CompteService {

    @GET("banque/comptes")
    @Headers("Accept: application/json")
    Call<List<Compte>> obtenirListeComptesJson();

    @GET("banque/comptes")
    @Headers("Accept: application/xml")
    Call<CompteList> obtenirListeComptesXml();

    @GET("banque/comptes/{id}")
    Call<Compte> obtenirCompteParId(@Path("id") Long id);

    @POST("banque/comptes")
    Call<Compte> creerNouveauCompte(@Body Compte compte);

    @PUT("banque/comptes/{id}")
    Call<Compte> mettreAJourCompte(@Path("id") Long id, @Body Compte compte);

    @DELETE("banque/comptes/{id}")
    Call<Void> supprimerCompte(@Path("id") Long id);
}