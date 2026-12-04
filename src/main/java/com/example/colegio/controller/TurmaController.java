package com.example.colegio.controller;

import com.example.colegio.dto.AlunoTurmaDTO;
import com.example.colegio.model.Disciplina;
import com.example.colegio.model.Turma;
import com.example.colegio.service.TurmaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.ReportAsSingleViolation;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/turma")
@Tag(name = "turma", description = "Path para operações de turma")
public class TurmaController {
    private final TurmaService turmaService;

    public TurmaController(TurmaService turmaService) {
        this.turmaService = turmaService;
    }

    @Operation(summary = "Devolve turma", description = "Devolve a turma com o UUID informado")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Sucesso na busca pela turma",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Turma.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Turma não encontrada",
                    content = @Content
            )
    })
    @GetMapping("/uuid/{uuid}")
    public ResponseEntity<Turma> getTurmaByUuid(@PathVariable String uuid) {
        return ResponseEntity.ok(this.turmaService.getTurmaByUuid(uuid));
    }

    @Operation(summary = "Devolve todas turmas", description = "Devolve todas as turmas registradas")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Sucesso na operação",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Turma.class))
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Erro interno na API",
                    content = @Content
            )
    })
    @GetMapping("/get-all")
    public List<Turma> getTurmas() {
        return this.turmaService.getTurmas();
    }

    @Operation(summary = "Salva turma enviada", description = "Salva a turma enviada no JSON")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Turma criada",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Turma.class))
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Erro interno na API",
                    content = @Content
            )
    })
    @PostMapping
    public ResponseEntity<Turma> saveTurma(@RequestBody @Valid Turma turma, UriComponentsBuilder uriBuilder) {
        this.turmaService.saveTurma(turma);
        URI uri = uriBuilder.path("/turma/uuid/{uuid}").buildAndExpand(turma.getUuid()).toUri();
        return ResponseEntity.created(uri).body(turma);
    }

    @Operation(summary = "Update turma", description = "Faz update da turma passada de acordo com seu UUID")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Turma editada",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Turma.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Turma não encontrada",
                    content = @Content
            )
    })
    @PutMapping
    public ResponseEntity<Turma> updateTurmaByUuid(@RequestBody @Valid Turma turma) {
        return ResponseEntity.ok(this.turmaService.updateTurmaByUuid(turma));
    }

    @Operation(summary = "Deleta turma", description = "Deleta a turma enviada no JSON")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Turma deletada",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Turma.class))
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Erro interno na API",
                    content = @Content
            )
    })
    @DeleteMapping
    public ResponseEntity<?> deleteTurmaByUuid(@RequestBody @Valid Turma turma) {
        this.turmaService.deleteTurmaByUuid(turma);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Adiciona aluno", description = "Adiciona aluno à turma")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Operação realizada",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Turma.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Turma não encontrada",
                    content = @Content
            )
    })
    @PatchMapping("/add-aluno")
    public ResponseEntity<Turma> addAluno(@RequestBody @Valid AlunoTurmaDTO dto) {
        return ResponseEntity.ok(this.turmaService.addAluno(dto.getAluno(), dto.getTurma().getUuid().toString()));
    }
    @Operation(summary = "Remove aluno", description = "Remove aluno de turma")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Operação realizada",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Boolean.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Turma não encontrada",
                    content = @Content
            )
    })

    @PatchMapping("/remove-aluno")
    public ResponseEntity<Boolean> removeAluno(@RequestBody @Valid AlunoTurmaDTO dto) {
        return ResponseEntity.ok(this.turmaService.removeAluno(dto.getAluno(), dto.getTurma().getUuid().toString()));
    }

    @PatchMapping("/update-disciplina-by-uuid/{uuidTurma}/{uuidDisciplina}")
    public ResponseEntity<Turma> updateDisciplinaVinculada(@PathVariable String uuidTurma, @PathVariable String uuidDisciplina) {
        return ResponseEntity.ok(this.turmaService.updateDisciplinaVinculadaByUuid(uuidTurma, uuidDisciplina));
    }
}
