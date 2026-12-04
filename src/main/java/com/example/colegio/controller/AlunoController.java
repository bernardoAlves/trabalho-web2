package com.example.colegio.controller;

import com.example.colegio.model.Aluno;
import com.example.colegio.service.AlunoService;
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
@RequestMapping("/aluno")
@Tag(name = "aluno", description = "Path para operações de alunos")
public class AlunoController {

    private final AlunoService alunoService;

    public AlunoController(AlunoService alunoService) {
        this.alunoService = alunoService;
    }

    @GetMapping("/uuid/{uuid}")
    @Operation(summary = "Devolve aluno por UUID", description = "Devolve um Aluno que possua o UUID informado")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Sucesso na busca pelo Aluno com UUID informado",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Aluno.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Não foi encontrado recurso com o UUID informado",
                    content = @Content()
            )
    })
    public ResponseEntity<Aluno> getAlunoByUuid(@PathVariable String uuid) {
        return ResponseEntity.ok(this.alunoService.getAlunoByUuid(uuid));
    }

    @Operation(summary = "Devolve todos alunos", description = "Devolve uma lista com todos os alunos registrados")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Sucesso na operação",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Aluno.class))
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Erro interno na API",
                    content = @Content
            )
    })
    @GetMapping("/get-all")
    public List<Aluno> getAlunos() {
        return this.alunoService.getAlunos();
    }

    @Operation(summary = "Salva aluno", description = "Salva o aluno enviado no JSON")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Aluno criado",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Aluno.class))
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Erro interno na API",
                    content = @Content
            )
    })
    @PostMapping
    public ResponseEntity<Aluno> saveAluno(@RequestBody @Valid Aluno aluno, UriComponentsBuilder uriBuilder) {
        this.alunoService.saveAluno(aluno);
        URI uri = uriBuilder.path("/aluno/{uuid}").buildAndExpand(aluno.getUuid()).toUri();
        return ResponseEntity.created(uri).body(aluno);
    }

    @Operation(summary = "Update aluno", description = "Edita o aluno enviado no JSON")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Update de aluno feito",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Aluno.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Aluno não encontrado",
                    content = @Content
            )
    })
    @PutMapping
    public ResponseEntity<Aluno> updateAlunoByUuid(@RequestBody @Valid Aluno aluno) {
        return ResponseEntity.ok(this.alunoService.updateAlunoByUuid(aluno));
    }

    @Operation(summary = "Deleta aluno", description = "Deleta o aluno enviado no JSON")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "204",
                    description = "Aluno deletado",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Aluno.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Aluno não encontrado"
            )
    })
    @DeleteMapping
    public ResponseEntity<?> deleteAlunoByUuid(@RequestBody @Valid Aluno aluno) {
        this.alunoService.deleteAlunoByUuid(aluno);
        return ResponseEntity.noContent().build();
    }
}
