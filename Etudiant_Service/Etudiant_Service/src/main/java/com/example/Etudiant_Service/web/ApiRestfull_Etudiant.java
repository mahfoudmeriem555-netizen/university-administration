package com.example.Etudiant_Service.web;




import com.example.Etudiant_Service.DTO.RequestEtudiantDTO;
import com.example.Etudiant_Service.DTO.ResponseEtudiantDTO;
import com.example.Etudiant_Service.service.EtudiantServiceImpl;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

        import java.util.List;

@OpenAPIDefinition(
        info = @Info(
                title = "Gestion des Étudiants",
                description = "Offre la gestion des étudiants et la communication avec le microservice Filière.",
                version = "1.0.0"
        ),
        servers = @Server(url = "http://localhost:8082/")
)
@RestController
@RequestMapping("/v1/etudiants")
public class ApiRestfull_Etudiant {

    private final EtudiantServiceImpl etudiantService;

    public ApiRestfull_Etudiant(EtudiantServiceImpl etudiantService) {
        this.etudiantService = etudiantService;
    }

    // ----------------------------------------------------------
    // Ajouter un étudiant
    // ----------------------------------------------------------
    @Operation(
            summary = "Ajouter un étudiant",
            description = "Ajoute un nouvel étudiant avec son identifiant de filière.",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    required = true,
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = RequestEtudiantDTO.class)
                    )
            ),
            responses = {
                    @ApiResponse(responseCode = "200", description = "Étudiant ajouté avec succès",
                            content = @Content(mediaType = "application/json",
                                    schema = @Schema(implementation = ResponseEtudiantDTO.class))),
                    @ApiResponse(responseCode = "400", description = "Erreur côté client (données invalides)"),
                    @ApiResponse(responseCode = "500", description = "Erreur côté serveur")
            }
    )
    @PostMapping
    public ResponseEntity<ResponseEtudiantDTO> addEtudiant(@RequestBody RequestEtudiantDTO requestEtudiantDTO) {
        return ResponseEntity.ok(etudiantService.addEtudiant(requestEtudiantDTO));
    }

    // ----------------------------------------------------------
    // Lister tous les étudiants
    // ----------------------------------------------------------
    @Operation(
            summary = "Lister tous les étudiants",
            description = "Récupère la liste complète des étudiants.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Liste récupérée avec succès",
                            content = @Content(mediaType = "application/json",
                                    array = @ArraySchema(schema = @Schema(implementation = ResponseEtudiantDTO.class)))),
                    @ApiResponse(responseCode = "500", description = "Erreur côté serveur")
            }
    )
    @GetMapping
    public ResponseEntity<List<ResponseEtudiantDTO>> getAllEtudiants() {
        return ResponseEntity.ok(etudiantService.getAllEtudiants());
    }

    // ----------------------------------------------------------
    // Récupérer un étudiant par ID
    // ----------------------------------------------------------
    @Operation(
            summary = "Récupérer un étudiant par ID",
            description = "Renvoie les informations d’un étudiant spécifique.",
            parameters = @Parameter(name = "id", description = "Identifiant unique de l’étudiant", required = true),
            responses = {
                    @ApiResponse(responseCode = "200", description = "Étudiant trouvé",
                            content = @Content(mediaType = "application/json",
                                    schema = @Schema(implementation = ResponseEtudiantDTO.class))),
                    @ApiResponse(responseCode = "404", description = "Étudiant introuvable"),
                    @ApiResponse(responseCode = "500", description = "Erreur côté serveur")
            }
    )
    @GetMapping("/{id}")
    public ResponseEntity<ResponseEtudiantDTO> getbyid(@PathVariable Integer id) {
        return ResponseEntity.ok(etudiantService.getEtudiantById(id));
    }

    // ----------------------------------------------------------
    // Mettre à jour un étudiant
    // ----------------------------------------------------------
    @Operation(
            summary = "Mettre à jour un étudiant",
            description = "Met à jour les informations d’un étudiant existant.",
            parameters = @Parameter(name = "id", description = "Identifiant unique de l’étudiant à modifier", required = true),
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    required = true,
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = RequestEtudiantDTO.class)
                    )
            ),
            responses = {
                    @ApiResponse(responseCode = "200", description = "Étudiant mis à jour avec succès",
                            content = @Content(mediaType = "application/json",
                                    schema = @Schema(implementation = ResponseEtudiantDTO.class))),
                    @ApiResponse(responseCode = "404", description = "Étudiant introuvable"),
                    @ApiResponse(responseCode = "400", description = "Erreur de validation des données"),
                    @ApiResponse(responseCode = "500", description = "Erreur côté serveur")
            }
    )
    @PutMapping("/{id}")
    public ResponseEntity<ResponseEtudiantDTO> update(@PathVariable Integer id,
                                                      @RequestBody RequestEtudiantDTO requestEtudiantDTO) {
        return ResponseEntity.ok(etudiantService.updateEtudiant(id, requestEtudiantDTO));
    }

    // ----------------------------------------------------------
    // Supprimer un étudiant
    // ----------------------------------------------------------
    @Operation(
            summary = "Supprimer un étudiant",
            description = "Supprime un étudiant existant à partir de son id.",
            parameters = @Parameter(name = "id", description = "Identifiant de l’étudiant à supprimer", required = true),
            responses = {
                    @ApiResponse(responseCode = "200", description = "Étudiant supprimé avec succès"),
                    @ApiResponse(responseCode = "404", description = "Étudiant introuvable"),
                    @ApiResponse(responseCode = "500", description = "Erreur côté serveur")
            }
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        etudiantService.deleteEtudiant(id);
        return ResponseEntity.ok().build();
    }
}
// Contrôleur REST exposant les endpoints CRUD pour la gestion des étudiants.
// Utilise EtudiantServiceImpl pour la logique métier et Swagger pour la documentation API.
// Permet de créer, lire, mettre à jour et supprimer des étudiants tout en intégrant les informations de filière.
