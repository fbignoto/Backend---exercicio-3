package br.edu.uniacademia.aquarismo.service;

import br.edu.uniacademia.aquarismo.dto.peixe.PeixeCreateDTO;
import br.edu.uniacademia.aquarismo.dto.peixe.PeixeResponseDTO;
import br.edu.uniacademia.aquarismo.exceptions.CampoVazioException;
import br.edu.uniacademia.aquarismo.exceptions.DadosInvalidosException;
import br.edu.uniacademia.aquarismo.exceptions.RecursoNaoEncontradoException;
import br.edu.uniacademia.aquarismo.model.Peixe;
import br.edu.uniacademia.aquarismo.model.Tanque;
import br.edu.uniacademia.aquarismo.model.enm.ESexoPeixe;
import br.edu.uniacademia.aquarismo.model.enm.EStatusPeixe;
import br.edu.uniacademia.aquarismo.repository.PeixeRepository;
import br.edu.uniacademia.aquarismo.repository.TanqueRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PeixeService {

    @Autowired
    private PeixeRepository peixeRepository;

    @Autowired
    private TanqueRepository tanqueRepository;

    // ── CRUD ──────────────────────────────────────────────────────────────────

    public PeixeResponseDTO salvar(PeixeCreateDTO dto) {
        if (dto.getNome() == null || dto.getNome().isBlank()) {
            throw new CampoVazioException("nome");
        }
        if (dto.getTanqueId() == null) {
            throw new CampoVazioException("tanqueId");
        }

        Tanque tanque = tanqueRepository.findById(dto.getTanqueId())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Tanque", dto.getTanqueId()));

        if (!tanque.isAtivo()) {
            throw new DadosInvalidosException("Não é possível adicionar peixes a um tanque inativo.");
        }

        Peixe peixe = new Peixe();
        peixe.setNome(dto.getNome());
        peixe.setEspecie(dto.getEspecie());
        peixe.setCor(dto.getCor());
        peixe.setSexo(dto.getSexo());
        peixe.setTamanhoEstimadoCm(dto.getTamanhoEstimadoCm());
        peixe.setDataNascimento(dto.getDataNascimento());
        peixe.setTanque(tanque);
        peixe.setStatus(dto.getStatus() != null ? dto.getStatus() : EStatusPeixe.VIVO);
        peixe.setObservacoes(dto.getObservacoes());

        peixeRepository.save(peixe);
        return toDTO(peixe);
    }

    public List<PeixeResponseDTO> listarTodos() {
        return peixeRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public PeixeResponseDTO buscarPorId(Integer id) {
        Peixe peixe = peixeRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Peixe", id));
        return toDTO(peixe);
    }

    public PeixeResponseDTO atualizar(Integer id, PeixeCreateDTO dto) {
        Peixe peixe = peixeRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Peixe", id));

        if (dto.getNome() == null || dto.getNome().isBlank()) {
            throw new CampoVazioException("nome");
        }

        Tanque tanque = tanqueRepository.findById(dto.getTanqueId())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Tanque", dto.getTanqueId()));

        peixe.setNome(dto.getNome());
        peixe.setEspecie(dto.getEspecie());
        peixe.setCor(dto.getCor());
        peixe.setSexo(dto.getSexo());
        peixe.setTamanhoEstimadoCm(dto.getTamanhoEstimadoCm());
        peixe.setDataNascimento(dto.getDataNascimento());
        peixe.setTanque(tanque);
        if (dto.getStatus() != null) peixe.setStatus(dto.getStatus());
        peixe.setObservacoes(dto.getObservacoes());

        peixeRepository.save(peixe);
        return toDTO(peixe);
    }

    public void remover(Integer id) {
        if (!peixeRepository.existsById(id)) {
            throw new RecursoNaoEncontradoException("Peixe", id);
        }
        peixeRepository.deleteById(id);
    }

    // ── CONSULTAS (10 métodos) ─────────────────────────────────────────────────

    // 1. Buscar por espécie (parcial, case-insensitive)
    public List<PeixeResponseDTO> buscarPorEspecie(String especie) {
        return peixeRepository.findByEspecieContainingIgnoreCase(especie).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    // 2. Buscar por status
    public List<PeixeResponseDTO> buscarPorStatus(EStatusPeixe status) {
        return peixeRepository.findByStatus(status).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    // 3. Buscar por tanque
    public List<PeixeResponseDTO> buscarPorTanque(Integer tanqueId) {
        if (!tanqueRepository.existsById(tanqueId)) {
            throw new RecursoNaoEncontradoException("Tanque", tanqueId);
        }
        return peixeRepository.findByTanqueId(tanqueId).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    // 4. Buscar por sexo
    public List<PeixeResponseDTO> buscarPorSexo(ESexoPeixe sexo) {
        return peixeRepository.findBySexo(sexo).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    // 5. Buscar por faixa de tamanho
    public List<PeixeResponseDTO> buscarPorFaixaTamanho(double min, double max) {
        if (min < 0 || max < 0 || min > max) {
            throw new DadosInvalidosException("Faixa de tamanho inválida: min=" + min + " max=" + max);
        }
        return peixeRepository.findByTamanhoEstimadoCmBetween(min, max).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    // 6. Listar somente peixes vivos
    public List<PeixeResponseDTO> buscarVivos() {
        return peixeRepository.findByStatus(EStatusPeixe.VIVO).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    // 7. Listar somente peixes em quarentena
    public List<PeixeResponseDTO> buscarEmQuarentena() {
        return peixeRepository.findByStatus(EStatusPeixe.QUARENTENA).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    // 8. Buscar por nome (parcial)
    public List<PeixeResponseDTO> buscarPorNome(String nome) {
        return peixeRepository.findByNomeContainingIgnoreCase(nome).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    // 9. Buscar peixes de um tanque com status específico
    public List<PeixeResponseDTO> buscarPorTanqueEStatus(Integer tanqueId, EStatusPeixe status) {
        if (!tanqueRepository.existsById(tanqueId)) {
            throw new RecursoNaoEncontradoException("Tanque", tanqueId);
        }
        return peixeRepository.findByTanqueIdAndStatus(tanqueId, status).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    // 10. Listar peixes vendidos
    public List<PeixeResponseDTO> buscarVendidos() {
        return peixeRepository.findByStatus(EStatusPeixe.VENDIDO).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    // ── Conversão ─────────────────────────────────────────────────────────────

    private PeixeResponseDTO toDTO(Peixe p) {
        return new PeixeResponseDTO(
                p.getId(),
                p.getNome(),
                p.getEspecie(),
                p.getCor(),
                p.getSexo(),
                p.getTamanhoEstimadoCm(),
                p.getDataNascimento(),
                p.getTanque().getId(),
                p.getTanque().getNome(),
                p.getStatus(),
                p.getObservacoes()
        );
    }
}
