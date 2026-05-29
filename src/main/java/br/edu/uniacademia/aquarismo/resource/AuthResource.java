package br.edu.uniacademia.aquarismo.resource;

import br.edu.uniacademia.aquarismo.dto.LoginDTO;
import br.edu.uniacademia.aquarismo.dto.RegisterDTO;
import br.edu.uniacademia.aquarismo.dto.TokenDTO;
import br.edu.uniacademia.aquarismo.model.Usuario;
import br.edu.uniacademia.aquarismo.service.JwtService;
import br.edu.uniacademia.aquarismo.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@Tag(name = "Autenticação", description = "Endpoints públicos de cadastro e login")
public class AuthResource {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private UsuarioService usuarioService;

    @Operation(summary = "Realiza o login e retorna um token JWT")
    @PostMapping("/login")
    public ResponseEntity<TokenDTO> login(@Valid @RequestBody LoginDTO loginDTO) {
        UsernamePasswordAuthenticationToken authToken =
                new UsernamePasswordAuthenticationToken(loginDTO.getLogin(), loginDTO.getSenha());

        Authentication authentication = authenticationManager.authenticate(authToken);
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();

        String jwt = jwtService.gerarToken(userDetails);

        return ResponseEntity.ok(new TokenDTO(jwt, jwtService.extrairExpiracao(jwt)));
    }

    @Operation(summary = "Cadastra um novo usuário no sistema")
    @PostMapping("/register")
    public ResponseEntity<Usuario> register(@Valid @RequestBody RegisterDTO dto) {
        Usuario novo = usuarioService.registrar(dto);
        novo.setSenha(null);
        return ResponseEntity.status(HttpStatus.CREATED).body(novo);
    }
}
