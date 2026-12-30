package ma.projet.restclient;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.textfield.TextInputEditText;
import ma.projet.restclient.adapter.CompteAdapter;
import ma.projet.restclient.entities.Compte;
import ma.projet.restclient.repository.CompteRepository;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class MainActivity extends AppCompatActivity implements
        CompteAdapter.OnDeleteClickListener,
        CompteAdapter.OnUpdateClickListener {

    private CompteAdapter adapter;
    private String currentFormat = "JSON";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new CompteAdapter(this, this);
        recyclerView.setAdapter(adapter);

        RadioGroup formatGroup = findViewById(R.id.formatGroup);
        formatGroup.setOnCheckedChangeListener((group, checkedId) -> {
            currentFormat = (checkedId == R.id.radioXml) ? "XML" : "JSON";
            loadData(currentFormat);
        });

        FloatingActionButton fabAdd = findViewById(R.id.fabAdd);
        fabAdd.setOnClickListener(v -> showAddCompteDialog());

        loadData(currentFormat);
    }

    private void loadData(String format) {
        CompteRepository repository = new CompteRepository(format);
        repository.getAllCompte(new Callback<List<Compte>>() {
            @Override
            public void onResponse(Call<List<Compte>> call, Response<List<Compte>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    runOnUiThread(() -> adapter.updateData(response.body()));
                }
            }

            @Override
            public void onFailure(Call<List<Compte>> call, Throwable t) {
                runOnUiThread(() -> Toast.makeText(MainActivity.this, "Erreur: " + t.getMessage(), Toast.LENGTH_SHORT).show());
            }
        });
    }

    private void showAddCompteDialog() {
        View view = LayoutInflater.from(this).inflate(R.layout.dialog_add_compte, null);
        TextInputEditText etSolde = view.findViewById(R.id.etSolde);
        RadioGroup typeGroup = view.findViewById(R.id.typeGroup);

        new AlertDialog.Builder(this)
                .setTitle("Ajouter un compte")
                .setView(view)
                .setPositiveButton("Ajouter", (dialog, which) -> {
                    double solde = Double.parseDouble(String.valueOf(etSolde.getText()));
                    String type = typeGroup.getCheckedRadioButtonId() == R.id.radioEpargne ? "EPARGNE" : "COURANT";
                    String date = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
                    Compte compte = new Compte(null, solde, type, date);
                    new CompteRepository(currentFormat).addCompte(compte, new Callback<Compte>() {
                        @Override
                        public void onResponse(Call<Compte> call, Response<Compte> response) {
                            runOnUiThread(() -> {
                                Toast.makeText(MainActivity.this, "Compte ajouté", Toast.LENGTH_SHORT).show();
                                loadData(currentFormat);
                            });
                        }

                        @Override
                        public void onFailure(Call<Compte> call, Throwable t) {
                            runOnUiThread(() -> Toast.makeText(MainActivity.this, "Erreur: " + t.getMessage(), Toast.LENGTH_SHORT).show());
                        }
                    });
                })
                .setNegativeButton("Annuler", null)
                .show();
    }

    @Override
    public void onUpdateClick(Compte compte) {
        View view = LayoutInflater.from(this).inflate(R.layout.dialog_add_compte, null);
        TextInputEditText etSolde = view.findViewById(R.id.etSolde);
        RadioGroup typeGroup = view.findViewById(R.id.typeGroup);
        etSolde.setText(String.valueOf(compte.getSolde()));
        typeGroup.check("EPARGNE".equals(compte.getType()) ? R.id.radioEpargne : R.id.radioCourant);

        new AlertDialog.Builder(this)
                .setTitle("Modifier le compte")
                .setView(view)
                .setPositiveButton("Enregistrer", (dialog, which) -> {
                    compte.setSolde(Double.parseDouble(String.valueOf(etSolde.getText())));
                    compte.setType(typeGroup.getCheckedRadioButtonId() == R.id.radioEpargne ? "EPARGNE" : "COURANT");
                    new CompteRepository(currentFormat).updateCompte(compte.getId(), compte, new Callback<Compte>() {
                        @Override
                        public void onResponse(Call<Compte> call, Response<Compte> response) {
                            runOnUiThread(() -> {
                                Toast.makeText(MainActivity.this, "Compte modifié", Toast.LENGTH_SHORT).show();
                                loadData(currentFormat);
                            });
                        }

                        @Override
                        public void onFailure(Call<Compte> call, Throwable t) {
                            runOnUiThread(() -> Toast.makeText(MainActivity.this, "Erreur: " + t.getMessage(), Toast.LENGTH_SHORT).show());
                        }
                    });
                })
                .setNegativeButton("Annuler", null)
                .show();
    }

    @Override
    public void onDeleteClick(Compte compte) {
        new AlertDialog.Builder(this)
                .setTitle("Supprimer le compte")
                .setMessage("Confirmer la suppression du compte #" + compte.getId() + " ?")
                .setPositiveButton("Supprimer", (dialog, which) ->
                        new CompteRepository(currentFormat).deleteCompte(compte.getId(), new Callback<Void>() {
                            @Override
                            public void onResponse(Call<Void> call, Response<Void> response) {
                                runOnUiThread(() -> {
                                    Toast.makeText(MainActivity.this, "Compte supprimé", Toast.LENGTH_SHORT).show();
                                    loadData(currentFormat);
                                });
                            }

                            @Override
                            public void onFailure(Call<Void> call, Throwable t) {
                                runOnUiThread(() -> Toast.makeText(MainActivity.this, "Erreur: " + t.getMessage(), Toast.LENGTH_SHORT).show());
                            }
                        }))
                .setNegativeButton("Annuler", null)
                .show();
    }
}
