package com.example.colegio.controller;

import com.example.colegio.model.Disciplina;
import com.example.colegio.service.DisciplinaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/disciplina")
@Tag(name = "disciplina", description = "Path para operações de disciplinas")
public class DisciplinaController {

    private final DisciplinaService disciplinaService;

    public DisciplinaController(DisciplinaService disciplinaService) {
        this.disciplinaService = disciplinaService;
    }


    @Operation(summary = "Devolve disciplina", description = "Devolve a disciplina com o UUID informado")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Sucesso na busca pela disciplina",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Disciplina.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Disciplina não encontrada",
                    content = @Content
            )
    })
    @GetMapping("/uuid/{uuid}")
    public ResponseEntity<Disciplina> getDisciplinaByUuid(@PathVariable String uuid) {
        return ResponseEntity.ok(this.disciplinaService.getDisciplinaByUuid(uuid));
    }

    @Operation(summary = "Devolve todas disciplinas", description = "Devolve todas as disciplinas registradas")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Sucesso na operação",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Disciplina.class))
            )
    })
    @GetMapping("/get-all")
    public List<Disciplina> getDisciplinas() {
        return this.disciplinaService.getDisciplinas();
    }

    @Operation(summary = "Salva Disciplina enviada", description = "Salva a disciplina enviada no JSON")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Disciplina criada",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Disciplina.class))
            )
    })
    @PostMapping
    public ResponseEntity<Disciplina> saveDisciplina(@RequestBody @Valid Disciplina disciplina, UriComponentsBuilder uriBuilder) {
       this.disciplinaService.saveDisciplina(disciplina);
       URI uri = uriBuilder.path("/disciplina/uuid/{uuid}").buildAndExpand(disciplina.getUuid()).toUri();
       return ResponseEntity.created(uri).body(disciplina);
    }

    @Operation(summary = "Update disciplina", description = "Faz update da disciplina passada de acordo com seu UUID")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Disciplina editada",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Disciplina.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Disciplina não encontrada",
                    content = @Content
            )
    })
    @PutMapping
    public ResponseEntity<Disciplina> updateDisciplinaByUuid(@RequestBody @Valid Disciplina disciplina) {
        return ResponseEntity.ok(this.disciplinaService.updateDisciplinaByUuid(disciplina));
    }

    @Operation(summary = "Deleta disciplina", description = "Deleta a disciplina enviada no JSON")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Disciplina deletada",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Disciplina.class))
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Erro interno na API",
                    content = @Content
            )
    })
    @DeleteMapping
    public ResponseEntity<?> deleteDisciplinaByUuid(@RequestBody @Valid Disciplina disciplina) {
        this.disciplinaService.deleteDisciplinaByUuid(disciplina);
        return ResponseEntity.noContent().build();
    }
}
