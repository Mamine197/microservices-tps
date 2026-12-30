package ma.projet.soapclient.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.chip.Chip
import ma.projet.soapclient.R
import ma.projet.soapclient.beans.Compte
import java.text.SimpleDateFormat
import java.util.Locale

class CompteAdapter : RecyclerView.Adapter<CompteAdapter.CompteViewHolder>() {
    private var comptes = mutableListOf<Compte>()
    var onEditClick: ((Compte) -> Unit)? = null
    var onDeleteClick: ((Compte) -> Unit)? = null

    fun updateComptes(newComptes: List<Compte>) {
        comptes = newComptes.toMutableList()
        notifyDataSetChanged()
    }

    fun removeCompte(compte: Compte) {
        val index = comptes.indexOfFirst { it.id == compte.id }
        if (index != -1) {
            comptes.removeAt(index)
            notifyItemRemoved(index)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CompteViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item, parent, false)
        return CompteViewHolder(view)
    }

    override fun onBindViewHolder(holder: CompteViewHolder, position: Int) {
        val compte = comptes[position]
        val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
        holder.textId.text = "Compte Numéro ${compte.id}"
        holder.textSolde.text = "${compte.solde} DH"
        holder.textType.text = compte.type.name
        holder.textDate.text = sdf.format(compte.dateCreation)
        holder.btnEdit.setOnClickListener { onEditClick?.invoke(compte) }
        holder.btnDelete.setOnClickListener { onDeleteClick?.invoke(compte) }
    }

    override fun getItemCount(): Int = comptes.size

    class CompteViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val textId: TextView = view.findViewById(R.id.textId)
        val textSolde: TextView = view.findViewById(R.id.textSolde)
        val textType: Chip = view.findViewById(R.id.textType)
        val textDate: TextView = view.findViewById(R.id.textDate)
        val btnEdit: ImageButton = view.findViewById(R.id.btnEdit)
        val btnDelete: ImageButton = view.findViewById(R.id.btnDelete)
    }
}
