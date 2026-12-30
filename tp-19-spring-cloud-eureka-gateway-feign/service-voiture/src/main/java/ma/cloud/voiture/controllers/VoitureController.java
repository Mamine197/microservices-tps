package ma.cloud.voiture.controllers;

import ma.cloud.voiture.entities.Voiture;
import ma.cloud.voiture.repositories.VoitureRepository;
import ma.cloud.voiture.services.ClientService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class VoitureController {
    private final VoitureRepository voitureRepository;
    private final ClientService clientService;

    public VoitureController(VoitureRepository voitureRepository, ClientService clientService) {
        this.voitureRepository = voitureRepository;
        this.clientService = clientService;
    }

    @GetMapping("/voitures")
    public List<Voiture> findAll() {
        List<Voiture> voitures = voitureRepository.findAll();
        voitures.forEach(v -> v.setClient(clientService.clientById(v.getIdClient())));
        return voitures;
    }

    @GetMapping("/voitures/{id}")
    public ResponseEntity<Voiture> findById(@PathVariable Long id) {
        return voitureRepository.findById(id)
                .map(v -> {
                    v.setClient(clientService.clientById(v.getIdClient()));
                    return ResponseEntity.ok(v);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/voitures/client/{id}")
    public List<Voiture> findByClient(@PathVariable Long id) {
        return voitureRepository.findByIdClient(id);
    }

    @PostMapping("/voitures/{clientId}")
    public Voiture save(@PathVariable Long clientId, @RequestBody Voiture voiture) {
        voiture.setIdClient(clientId);
        return voitureRepository.save(voiture);
    }

    @PutMapping("/voitures/{id}")
    public ResponseEntity<Voiture> update(@PathVariable Long id, @RequestBody Voiture body) {
        return voitureRepository.findById(id)
                .map(v -> {
                    v.setMatricule(body.getMatricule());
                    v.setMarque(body.getMarque());
                    v.setModel(body.getModel());
                    return ResponseEntity.ok(voitureRepository.save(v));
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
