package com.projet.restclient.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.projet.restclient.R;
import com.projet.restclient.entities.Compte;

import java.util.ArrayList;
import java.util.List;

public class CompteAdapter extends RecyclerView.Adapter<CompteAdapter.ViewHolderCompte> {
    public interface ListenerSuppression {
        void surClicSuppression(Compte compte);
    }
    public interface ListenerModification {
        void surClicModification(Compte compte);
    }

    private List<Compte> listeComptes;
    private ListenerSuppression listenerSuppression;
    private ListenerModification listenerModification;

    public CompteAdapter(ListenerSuppression listenerSuppression, ListenerModification listenerModification) {
        this.listeComptes = new ArrayList<>();
        this.listenerSuppression = listenerSuppression;
        this.listenerModification = listenerModification;
    }

    @NonNull
    @Override
    public ViewHolderCompte onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vue = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_compte, parent, false);
        return new ViewHolderCompte(vue);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderCompte holder, int position) {
        Compte compte = listeComptes.get(position);
        holder.afficherDonnees(compte);
    }

    @Override
    public int getItemCount() {
        return listeComptes.size();
    }

    public void actualiserListe(List<Compte> nouveauxComptes) {
        this.listeComptes.clear();
        this.listeComptes.addAll(nouveauxComptes);
        notifyDataSetChanged();
    }

    class ViewHolderCompte extends RecyclerView.ViewHolder {
        private TextView texteId, texteSolde, texteType, texteDate;
        private View boutonSupprimer, boutonModifier;

        public ViewHolderCompte(@NonNull View itemView) {
            super(itemView);
            texteId = itemView.findViewById(R.id.tvId);
            texteSolde = itemView.findViewById(R.id.tvSolde);
            texteType = itemView.findViewById(R.id.tvType);
            texteDate = itemView.findViewById(R.id.tvDate);
            boutonSupprimer = itemView.findViewById(R.id.btnDelete);
            boutonModifier = itemView.findViewById(R.id.btnEdit);
        }

        public void afficherDonnees(Compte compte) {
            texteId.setText("ID : " + compte.getId());
            texteSolde.setText(String.format("Solde : %.2f", compte.getSolde()));
            texteType.setText("Type : " + compte.getType());
            texteDate.setText("Date : " + compte.getDateCreation());

            boutonSupprimer.setOnClickListener(v -> {
                if (listenerSuppression != null) {
                    listenerSuppression.surClicSuppression(compte);
                }
            });
            boutonModifier.setOnClickListener(v -> {
                if (listenerModification != null) {
                    listenerModification.surClicModification(compte);
                }
            });
        }
    }
}