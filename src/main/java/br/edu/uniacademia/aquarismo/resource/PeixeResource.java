package br.edu.uniacademia.aquarismo.resource;

import br.edu.uniacademia.aquarismo.dto.peixe.PeixeCreateDTO;
import br.edu.uniacademia.aquarismo.dto.peixe.PeixeResponseDTO;
import br.edu.uniacademia.aquarismo.model.enm.ESexoPeixe;
import br.edu.uniacademia.aquarismo.model.enm.EStatusPeixe;
import br.edu.uniacademia.aquarismo.service.PeixeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/peixes")
@Tag(name = "Peixes", description = "Gestão de peixes do aquário")
@SecurityRequirement(name = "bearerAuth")
public class PeixeResource {

    @Autowired
    private PeixeService peixeService;

    // ── CRUD ──────────────────────────────────────────────────────────────────

    @Operation(summary = "Cadastra um novo peixe (ADMIN ou FUNCIONARIO)")
    @PreAuthorize("hasAnyRole('ADMIN','FUNCIONARIO')")
    @PostMapping
    public ResponseEntity<PeixeResponseDTO> cadastrar(@Valid @RequestBody PeixeCreateDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(peixeService.salvar(dto));
    }

    @Operation(summary = "Lista todos os peixes (qualquer usuário autenticado)")
    @GetMapping
    public ResponseEntity<List<PeixeResponseDTO>> listar() {
        return ResponseEntity.ok(peixeService.listarTodos());
    }

    @Operation(summary = "Busca um peixe por ID")
    @GetMapping("/{id}")
    public ResponseEntity<PeixeResponseDTO> buscarPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(peixeService.buscarPorId(id));
    }

    @Operation(summary = "Atualiza um peixe (ADMIN ou FUNCIONARIO)")
    @PreAuthorize("hasAnyRole('ADMIN','FUNCIONARIO')")
    @PutMapping("/{id}")
    public ResponseEntity<PeixeResponseDTO> atualizar(@PathVariable Integer id,
                                                       @Valid @RequestBody PeixeCreateDTO dto) {
        return ResponseEntity.ok(peixeService.atualizar(id, dto));
    }

    @Operation(summary = "Remove um peixe (somente ADMIN)")
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Integer id) {
        peixeService.remover(id);
        return ResponseEntity.noContent().build();
    }

    // ── CONSULTAS ─────────────────────────────────────────────────────────────

    @GetMapping("/especie")
    public ResponseEntity<List<PeixeResponseDTO>> buscarPorEspecie(@RequestParam String especie) {
        return ResponseEntity.ok(peixeService.buscarPorEspecie(especie));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<PeixeResponseDTO>> buscarPorStatus(@PathVariable EStatusPeixe status) {
        return ResponseEntity.ok(peixeService.buscarPorStatus(status));
    }

    @GetMapping("/tanque/{tanqueId}")
    public ResponseEntity<List<PeixeResponseDTO>> buscarPorTanque(@PathVariable Integer tanqueId) {
        return ResponseEntity.ok(peixeService.buscarPorTanque(tanqueId));
    }

    @GetMapping("/sexo/{sexo}")
    public ResponseEntity<List<PeixeResponseDTO>> buscarPorSexo(@PathVariable ESexoPeixe sexo) {
        return ResponseEntity.ok(peixeService.buscarPorSexo(sexo));
    }

    @GetMapping("/tamanho")
    public ResponseEntity<List<PeixeResponseDTO>> buscarPorFaixaTamanho(@RequestParam double min,
                                                                          @RequestParam double max) {
        return ResponseEntity.ok(peixeService.buscarPorFaixaTamanho(min, max));
    }

    @GetMapping("/vivos")
    public ResponseEntity<List<PeixeResponseDTO>> buscarVivos() {
        return ResponseEntity.ok(peixeService.buscarVivos());
    }

    @Operation(summary = "Consulta peixes em quarentena (ADMIN ou FUNCIONARIO)")
    @PreAuthorize("hasAnyRole('ADMIN','FUNCIONARIO')")
    @GetMapping("/quarentena")
    public ResponseEntity<List<PeixeResponseDTO>> buscarEmQuarentena() {
        return ResponseEntity.ok(peixeService.buscarEmQuarentena());
    }

    @Operation(summary = "Consulta peixes vendidos (somente ADMIN)")
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/vendidos")
    public ResponseEntity<List<PeixeResponseDTO>> buscarVendidos() {
        return ResponseEntity.ok(peixeService.buscarVendidos());
    }

    @GetMapping("/nome")
    public ResponseEntity<List<PeixeResponseDTO>> buscarPorNome(@RequestParam String nome) {
        return ResponseEntity.ok(peixeService.buscarPorNome(nome));
    }

    @GetMapping("/tanque/{tanqueId}/status/{status}")
    public ResponseEntity<List<PeixeResponseDTO>> buscarPorTanqueEStatus(@PathVariable Integer tanqueId,
                                                                           @PathVariable EStatusPeixe status) {
        return ResponseEntity.ok(peixeService.buscarPorTanqueEStatus(tanqueId, status));
    }
}
