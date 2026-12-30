package ma.projet.soapclient

import android.os.Bundle
import android.widget.RadioGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.textfield.TextInputEditText
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import ma.projet.soapclient.adapter.CompteAdapter
import ma.projet.soapclient.beans.TypeCompte
import ma.projet.soapclient.ws.Service

class MainActivity : AppCompatActivity() {
    private val service = Service()
    private val adapter = CompteAdapter()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recyclerView: RecyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        adapter.onDeleteClick = { compte ->
            MaterialAlertDialogBuilder(this)
                .setTitle("Supprimer le compte")
                .setMessage("Confirmer la suppression du compte ${compte.id} ?")
                .setPositiveButton("Supprimer") { _, _ ->
                    lifecycleScope.launch(Dispatchers.IO) {
                        val deleted = compte.id?.let { service.deleteCompte(it) } ?: false
                        withContext(Dispatchers.Main) {
                            if (deleted) {
                                adapter.removeCompte(compte)
                                Toast.makeText(this@MainActivity, "Compte supprimé", Toast.LENGTH_SHORT).show()
                            }
                        }
                    }
                }
                .setNegativeButton("Annuler", null)
                .show()
        }

        findViewById<FloatingActionButton>(R.id.fabAdd).setOnClickListener {
            showAddDialog()
        }

        loadComptes()
    }

    private fun loadComptes() {
        lifecycleScope.launch(Dispatchers.IO) {
            val list = runCatching { service.getComptes() }.getOrDefault(emptyList())
            withContext(Dispatchers.Main) {
                adapter.updateComptes(list)
            }
        }
    }

    private fun showAddDialog() {
        val view = layoutInflater.inflate(R.layout.popup, null)
        val etSolde = view.findViewById<TextInputEditText>(R.id.etSolde)
        val typeGroup = view.findViewById<RadioGroup>(R.id.typeGroup)

        MaterialAlertDialogBuilder(this)
            .setTitle("Nouveau compte")
            .setView(view)
            .setPositiveButton("Créer") { _, _ ->
                val solde = etSolde.text?.toString()?.toDoubleOrNull() ?: 0.0
                val type = if (typeGroup.checkedRadioButtonId == R.id.radioEpargne) {
                    TypeCompte.EPARGNE
                } else {
                    TypeCompte.COURANT
                }
                lifecycleScope.launch(Dispatchers.IO) {
                    service.createCompte(solde, type)
                    withContext(Dispatchers.Main) {
                        loadComptes()
                    }
                }
            }
            .setNegativeButton("Annuler", null)
            .show()
    }
}
