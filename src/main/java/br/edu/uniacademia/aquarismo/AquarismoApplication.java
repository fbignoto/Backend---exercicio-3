package br.edu.uniacademia.aquarismo;

import br.edu.uniacademia.aquarismo.model.*;
import br.edu.uniacademia.aquarismo.model.enm.ESexoPeixe;
import br.edu.uniacademia.aquarismo.model.enm.EStatusPeixe;
import br.edu.uniacademia.aquarismo.model.enm.ETipoAgua;
import br.edu.uniacademia.aquarismo.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;
import java.time.LocalDateTime;

@SpringBootApplication
public class AquarismoApplication {

    public static void main(String[] args) {
        SpringApplication.run(AquarismoApplication.class, args);
    }

    @Bean
    CommandLineRunner initDatabase(
            TanqueRepository tanqueRepo,
            PeixeRepository peixeRepo,
            ReproducaoRepository reproducaoRepo,
            VendaRepository vendaRepo,
            ParametrosAguaRepository parametrosRepo
    ) {
        return args -> {

            // --- Tanques ---
            Tanque tanqueDoce = new Tanque();
            tanqueDoce.setNome("Tanque Principal");
            tanqueDoce.setCapacidadeLitros(200);
            tanqueDoce.setTipoAgua(ETipoAgua.DOCE);
            tanqueDoce.setTemperaturaPadrao(26.0);
            tanqueDoce.setLocalizacao("Sala Principal");
            tanqueDoce.setAtivo(true);
            tanqueDoce.setDataCriacao(LocalDate.of(2023, 1, 10));
            tanqueRepo.save(tanqueDoce);

            Tanque tanqueSalgado = new Tanque();
            tanqueSalgado.setNome("Tanque Marinho");
            tanqueSalgado.setCapacidadeLitros(350);
            tanqueSalgado.setTipoAgua(ETipoAgua.SALGADA);
            tanqueSalgado.setTemperaturaPadrao(25.0);
            tanqueSalgado.setLocalizacao("Sala de Exposição");
            tanqueSalgado.setAtivo(true);
            tanqueSalgado.setDataCriacao(LocalDate.of(2023, 6, 20));
            tanqueRepo.save(tanqueSalgado);

            Tanque tanqueQuarentena = new Tanque();
            tanqueQuarentena.setNome("Tanque Quarentena");
            tanqueQuarentena.setCapacidadeLitros(50);
            tanqueQuarentena.setTipoAgua(ETipoAgua.DOCE);
            tanqueQuarentena.setTemperaturaPadrao(27.0);
            tanqueQuarentena.setLocalizacao("Depósito");
            tanqueQuarentena.setAtivo(true);
            tanqueQuarentena.setDataCriacao(LocalDate.of(2024, 2, 5));
            tanqueRepo.save(tanqueQuarentena);

            // --- Peixes ---
            Peixe neon = new Peixe();
            neon.setNome("Neon");
            neon.setEspecie("Paracheirodon innesi");
            neon.setCor("Azul e vermelho");
            neon.setSexo(ESexoPeixe.MACHO);
            neon.setTamanhoEstimadoCm(3.5);
            neon.setDataNascimento(LocalDate.of(2024, 1, 15));
            neon.setTanque(tanqueDoce);
            neon.setStatus(EStatusPeixe.VIVO);
            peixeRepo.save(neon);

            Peixe bettaFemea = new Peixe();
            bettaFemea.setNome("Betta");
            bettaFemea.setEspecie("Betta splendens");
            bettaFemea.setCor("Vermelho e azul");
            bettaFemea.setSexo(ESexoPeixe.FEMEA);
            bettaFemea.setTamanhoEstimadoCm(5.0);
            bettaFemea.setDataNascimento(LocalDate.of(2023, 11, 3));
            bettaFemea.setTanque(tanqueDoce);
            bettaFemea.setStatus(EStatusPeixe.VIVO);
            peixeRepo.save(bettaFemea);

            Peixe palhaco = new Peixe();
            palhaco.setNome("Peixe-Palhaço");
            palhaco.setEspecie("Amphiprion ocellaris");
            palhaco.setCor("Laranja e branco");
            palhaco.setSexo(ESexoPeixe.INDEFINIDO);
            palhaco.setTamanhoEstimadoCm(8.0);
            palhaco.setDataNascimento(LocalDate.of(2023, 8, 22));
            palhaco.setTanque(tanqueSalgado);
            palhaco.setStatus(EStatusPeixe.VIVO);
            peixeRepo.save(palhaco);

            Peixe disco = new Peixe();
            disco.setNome("Disco");
            disco.setEspecie("Symphysodon aequifasciatus");
            disco.setCor("Azul esverdeado");
            disco.setSexo(ESexoPeixe.MACHO);
            disco.setTamanhoEstimadoCm(15.0);
            disco.setDataNascimento(LocalDate.of(2022, 5, 10));
            disco.setTanque(tanqueDoce);
            disco.setStatus(EStatusPeixe.VENDIDO);
            peixeRepo.save(disco);

            // --- Reprodução ---
            Reproducao repro = new Reproducao();
            repro.setPeixeMae(bettaFemea);
            repro.setPeixePai(neon);
            repro.setDataReproducao(LocalDate.of(2024, 3, 10));
            repro.setQuantidadeFilhotes(42);
            repro.setTanqueReproducao(tanqueDoce);
            repro.setObservacoes("Reprodução bem-sucedida, filhotes saudáveis");
            reproducaoRepo.save(repro);

            // --- Venda ---
            Venda venda = new Venda();
            venda.setPeixe(disco);
            venda.setNomeComprador("João Silva");
            venda.setDataVenda(LocalDate.of(2024, 4, 1));
            venda.setValorVenda(350.00);
            venda.setFormaPagamento("PIX");
            venda.setObservacoes("Cliente fidelizado");
            vendaRepo.save(venda);

            // --- Parâmetros da Água ---
            ParametrosAgua params1 = new ParametrosAgua();
            params1.setTanque(tanqueDoce);
            params1.setDataHoraRegistro(LocalDateTime.now().minusDays(1));
            params1.setPh(7.2);
            params1.setTemperaturaCelsius(26.5);
            params1.setAmoniaMgL(0.0);
            params1.setNitritoMgL(0.1);
            params1.setNitrateMgL(10.0);
            params1.setDurezaGh(8.0);
            params1.setSalinidadePpt(0.0);
            params1.setObservacoes("Parâmetros estáveis");
            parametrosRepo.save(params1);

            ParametrosAgua params2 = new ParametrosAgua();
            params2.setTanque(tanqueSalgado);
            params2.setDataHoraRegistro(LocalDateTime.now());
            params2.setPh(8.2);
            params2.setTemperaturaCelsius(25.0);
            params2.setAmoniaMgL(0.0);
            params2.setNitritoMgL(0.0);
            params2.setNitrateMgL(5.0);
            params2.setDurezaGh(12.0);
            params2.setSalinidadePpt(35.0);
            params2.setObservacoes("Salinidade ajustada hoje");
            parametrosRepo.save(params2);

            System.out.println("===========================================");
            System.out.println(" Banco inicializado com sucesso!");
            System.out.println(" Tanques: " + tanqueRepo.count());
            System.out.println(" Peixes:  " + peixeRepo.count());
            System.out.println(" Vendas:  " + vendaRepo.count());
            System.out.println("===========================================");
        };
    }
}
