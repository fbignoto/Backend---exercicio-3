package br.edu.uniacademia.aquarismo.service;

import br.edu.uniacademia.aquarismo.dto.tanque.TanqueCreateDTO;
import br.edu.uniacademia.aquarismo.dto.tanque.TanqueResponseDTO;
import br.edu.uniacademia.aquarismo.exceptions.CampoVazioException;
import br.edu.uniacademia.aquarismo.exceptions.DadosInvalidosException;
import br.edu.uniacademia.aquarismo.exceptions.RecursoNaoEncontradoException;
import br.edu.uniacademia.aquarismo.model.Tanque;
import br.edu.uniacademia.aquarismo.model.enm.ETipoAgua;
import br.edu.uniacademia.aquarismo.repository.TanqueRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TanqueService {

    @Autowired
    private TanqueRepository tanqueRepository;

    // ── CRUD ──────────────────────────────────────────────────────────────────

    public TanqueResponseDTO salvar(TanqueCreateDTO dto) {
        if (dto.getNome() == null || dto.getNome().isBlank()) {
            throw new CampoVazioException("nome");
        }
        if (dto.getTipoAgua() == null) {
            throw new CampoVazioException("tipoAgua");
        }
        if (dto.getCapacidadeLitros() <= 0) {
            throw new DadosInvalidosException("A capacidade em litros deve ser maior que zero.");
        }
        if (tanqueRepository.findByNome(dto.getNome()).isPresent()) {
            throw new DadosInvalidosException("Já existe um tanque com o nome '" + dto.getNome() + "'.");
        }

        Tanque tanque = new Tanque();
        tanque.setNome(dto.getNome());
        tanque.setCapacidadeLitros(dto.getCapacidadeLitros());
        tanque.setTipoAgua(dto.getTipoAgua());
        tanque.setTemperaturaPadrao(dto.getTemperaturaPadrao());
        tanque.setLocalizacao(dto.getLocalizacao());
        tanque.setAtivo(dto.isAtivo());
        tanque.setDataCriacao(dto.getDataCriacao() != null ? dto.getDataCriacao() : LocalDate.now());

        tanqueRepository.save(tanque);
        return toDTO(tanque);
    }

    public List<TanqueResponseDTO> listarTodos() {
        return tanqueRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public TanqueResponseDTO buscarPorId(Integer id) {
        Tanque tanque = tanqueRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Tanque", id));
        return toDTO(tanque);
    }

    public TanqueResponseDTO atualizar(Integer id, TanqueCreateDTO dto) {
        Tanque tanque = tanqueRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Tanque", id));

        if (dto.getNome() == null || dto.getNome().isBlank()) {
            throw new CampoVazioException("nome");
        }
        if (dto.getCapacidadeLitros() <= 0) {
            throw new DadosInvalidosException("A capacidade em litros deve ser maior que zero.");
        }

        tanque.setNome(dto.getNome());
        tanque.setCapacidadeLitros(dto.getCapacidadeLitros());
        tanque.setTipoAgua(dto.getTipoAgua());
        tanque.setTemperaturaPadrao(dto.getTemperaturaPadrao());
        tanque.setLocalizacao(dto.getLocalizacao());
        tanque.setAtivo(dto.isAtivo());

        tanqueRepository.save(tanque);
        return toDTO(tanque);
    }

    public void remover(Integer id) {
        Tanque tanque = tanqueRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Tanque", id));

        if (!tanque.getPeixes().isEmpty()) {
            throw new DadosInvalidosException("Não é possível remover um tanque que possui peixes cadastrados.");
        }
        tanqueRepository.deleteById(id);
    }

    // ── CONSULTAS (10 métodos) ─────────────────────────────────────────────────

    // 1. Buscar por tipo de água
    public List<TanqueResponseDTO> buscarPorTipoAgua(ETipoAgua tipo) {
        return tanqueRepository.findByTipoAgua(tipo).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    // 2. Buscar tanques com capacidade mínima
    public List<TanqueResponseDTO> buscarPorCapacidadeMinima(double litros) {
        if (litros < 0) {
            throw new DadosInvalidosException("A capacidade mínima não pode ser negativa.");
        }
        return tanqueRepository.findByCapacidadeLitrosGreaterThanEqual(litros).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    // 3. Listar somente tanques ativos
    public List<TanqueResponseDTO> buscarAtivos() {
        return tanqueRepository.findByAtivoTrue().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    // 4. Listar somente tanques inativos
    public List<TanqueResponseDTO> buscarInativos() {
        return tanqueRepository.findByAtivoFalse().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    // 5. Buscar por localização (parcial, case-insensitive)
    public List<TanqueResponseDTO> buscarPorLocalizacao(String localizacao) {
        return tanqueRepository.findByLocalizacaoContainingIgnoreCase(localizacao).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    // 6. Buscar tanques com capacidade até um limite
    public List<TanqueResponseDTO> buscarPorCapacidadeMaxima(double litros) {
        if (litros < 0) {
            throw new DadosInvalidosException("A capacidade máxima não pode ser negativa.");
        }
        return tanqueRepository.findByCapacidadeLitrosLessThanEqual(litros).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    // ── Conversão ─────────────────────────────────────────────────────────────

    private TanqueResponseDTO toDTO(Tanque t) {
        return new TanqueResponseDTO(
                t.getId(),
                t.getNome(),
                t.getCapacidadeLitros(),
                t.getTipoAgua(),
                t.getTemperaturaPadrao(),
                t.getLocalizacao(),
                t.isAtivo(),
                t.getDataCriacao(),
                t.getPeixes().size()
        );
    }
}
