package br.edu.uniacademia.aquarismo.resource;

import br.edu.uniacademia.aquarismo.dto.tanque.TanqueCreateDTO;
import br.edu.uniacademia.aquarismo.dto.tanque.TanqueResponseDTO;
import br.edu.uniacademia.aquarismo.model.enm.ETipoAgua;
import br.edu.uniacademia.aquarismo.service.TanqueService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tanques")
public class TanqueResource {

    @Autowired
    private TanqueService tanqueService;

    // ── CRUD ──────────────────────────────────────────────────────────────────

    @PostMapping
    public ResponseEntity<TanqueResponseDTO> cadastrar(@Valid @RequestBody TanqueCreateDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(tanqueService.salvar(dto));
    }

    @GetMapping
    public ResponseEntity<List<TanqueResponseDTO>> listar() {
        return ResponseEntity.ok(tanqueService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TanqueResponseDTO> buscarPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(tanqueService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TanqueResponseDTO> atualizar(@PathVariable Integer id,
                                                        @Valid @RequestBody TanqueCreateDTO dto) {
        return ResponseEntity.ok(tanqueService.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Integer id) {
        tanqueService.remover(id);
        return ResponseEntity.noContent().build();
    }

    // ── CONSULTAS ─────────────────────────────────────────────────────────────

    @GetMapping("/tipo/{tipo}")
    public ResponseEntity<List<TanqueResponseDTO>> buscarPorTipoAgua(@PathVariable ETipoAgua tipo) {
        return ResponseEntity.ok(tanqueService.buscarPorTipoAgua(tipo));
    }

    @GetMapping("/capacidade/minima")
    public ResponseEntity<List<TanqueResponseDTO>> buscarPorCapacidadeMinima(@RequestParam double litros) {
        return ResponseEntity.ok(tanqueService.buscarPorCapacidadeMinima(litros));
    }

    @GetMapping("/capacidade/maxima")
    public ResponseEntity<List<TanqueResponseDTO>> buscarPorCapacidadeMaxima(@RequestParam double litros) {
        return ResponseEntity.ok(tanqueService.buscarPorCapacidadeMaxima(litros));
    }

    @GetMapping("/ativos")
    public ResponseEntity<List<TanqueResponseDTO>> buscarAtivos() {
        return ResponseEntity.ok(tanqueService.buscarAtivos());
    }

    @GetMapping("/inativos")
    public ResponseEntity<List<TanqueResponseDTO>> buscarInativos() {
        return ResponseEntity.ok(tanqueService.buscarInativos());
    }

    @GetMapping("/localizacao")
    public ResponseEntity<List<TanqueResponseDTO>> buscarPorLocalizacao(@RequestParam String localizacao) {
        return ResponseEntity.ok(tanqueService.buscarPorLocalizacao(localizacao));
    }
}
