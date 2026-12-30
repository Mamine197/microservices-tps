package ma.projet.restclient.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import ma.projet.restclient.R;
import ma.projet.restclient.entities.Compte;

import java.util.ArrayList;
import java.util.List;

public class CompteAdapter extends RecyclerView.Adapter<CompteAdapter.CompteViewHolder> {

    public interface OnDeleteClickListener {
        void onDeleteClick(Compte compte);
    }

    public interface OnUpdateClickListener {
        void onUpdateClick(Compte compte);
    }

    private List<Compte> comptes = new ArrayList<>();
    private final OnDeleteClickListener onDeleteClickListener;
    private final OnUpdateClickListener onUpdateClickListener;

    public CompteAdapter(OnDeleteClickListener deleteListener, OnUpdateClickListener updateListener) {
        this.onDeleteClickListener = deleteListener;
        this.onUpdateClickListener = updateListener;
    }

    public void updateData(List<Compte> newComptes) {
        this.comptes = newComptes != null ? newComptes : new ArrayList<>();
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public CompteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_compte, parent, false);
        return new CompteViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CompteViewHolder holder, int position) {
        Compte compte = comptes.get(position);
        holder.tvId.setText("ID: " + compte.getId());
        holder.tvSolde.setText(String.format("Solde: %.2f", compte.getSolde()));
        holder.tvType.setText("Type: " + compte.getType());
        holder.tvDate.setText("Date: " + compte.getDateCreation());

        holder.btnDelete.setOnClickListener(v -> {
            if (onDeleteClickListener != null) onDeleteClickListener.onDeleteClick(compte);
        });
        holder.btnEdit.setOnClickListener(v -> {
            if (onUpdateClickListener != null) onUpdateClickListener.onUpdateClick(compte);
        });
    }

    @Override
    public int getItemCount() {
        return comptes.size();
    }

    static class CompteViewHolder extends RecyclerView.ViewHolder {
        TextView tvId, tvSolde, tvType, tvDate;
        ImageButton btnDelete, btnEdit;

        CompteViewHolder(@NonNull View itemView) {
            super(itemView);
            tvId = itemView.findViewById(R.id.tvId);
            tvSolde = itemView.findViewById(R.id.tvSolde);
            tvType = itemView.findViewById(R.id.tvType);
            tvDate = itemView.findViewById(R.id.tvDate);
            btnDelete = itemView.findViewById(R.id.btnDelete);
            btnEdit = itemView.findViewById(R.id.btnEdit);
        }
    }
}
