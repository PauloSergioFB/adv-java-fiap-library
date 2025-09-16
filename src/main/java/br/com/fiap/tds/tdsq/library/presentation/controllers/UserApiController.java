package br.com.fiap.tds.tdsq.library.presentation.controllers;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import br.com.fiap.tds.tdsq.library.domainmodel.User;
import br.com.fiap.tds.tdsq.library.presentation.controllers.transferObjects.UserDTO;
import br.com.fiap.tds.tdsq.library.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestParam;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
@Tag(name = "Usuários", description = "Operações relacionadas a controle de usuários")
public class UserApiController {

    private final UserService<User, UUID> userService;

    @Operation(summary = "Listar todos os Usuários", method = "GET")
    @GetMapping
    public ResponseEntity<List<User>> findAll() {
        return ResponseEntity.ok(userService.findAll());
    }

    @Operation(summary = "Busca todos os Usuários por ID", method = "GET")
    @GetMapping("/{id}")
    public ResponseEntity<UserDTO> findById(@PathVariable("id") UUID id) {
        return userService.findById(id)
                .map(user -> ResponseEntity.ok(UserDTO.fromEntity(user)))
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Busca todos os Usuários por Nome", method = "GET")
    @GetMapping("/name")
    public ResponseEntity<List<UserDTO>> findAllByName(@RequestParam String name) {
        return ResponseEntity.ok(new ArrayList<>(userService.findByName(name)
                .stream()
                .map(UserDTO::fromEntity)
                .toList()));
    }

    @Operation(summary = "Busca todos os Usuários por Email", method = "GET")
    @GetMapping("/")
    public ResponseEntity<List<UserDTO>> findAllByEmail(@RequestParam String email) {
        return ResponseEntity.ok(new ArrayList<>(userService.findByEmail(email)
                .stream()
                .map(UserDTO::fromEntity)
                .toList()));
    }

    @Operation(summary = "Insere um novo Usuário", method = "POST")
    @PostMapping
    public ResponseEntity<UserDTO> save(@Valid @RequestBody UserDTO userDTO) {
        User newUser = userService.create(UserDTO.toEntity(userDTO));
        return new ResponseEntity<>(UserDTO.fromEntity(newUser), HttpStatus.CREATED);
    }

    @Operation(summary = "Atualiza totalmente um Usuário", method = "PUT")
    @PutMapping("/{id}")
    public ResponseEntity<UserDTO> update(@PathVariable("id") UUID id, @Valid @RequestBody UserDTO userDTO) {
        if (!userService.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found");
        }

        User user = UserDTO.toEntity(userDTO);
        user.setId(id);
        return new ResponseEntity<>(
                UserDTO.fromEntity(userService.create(user)),
                HttpStatus.CREATED);
    }

    @Operation(summary = "Atualiza parcialmente um Usuário", method = "PATH")
    @PatchMapping("/{id}")
    public ResponseEntity<UserDTO> partialUpdate(@PathVariable("id") UUID id, @Valid @RequestBody UserDTO userDTO) {
        try {
            User updatedUser = userService.partialUpdate(
                    userDTO.getId(),
                    UserDTO.toEntity(userDTO));

            return new ResponseEntity<>(
                    UserDTO.fromEntity(updatedUser),
                    HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            log.error(e.getMessage(), e);
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Deleta um Usuário por ID", method = "DELETE")
    @DeleteMapping
    public ResponseEntity<Void> deleteById(@RequestBody UUID id) {
        if (!userService.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found");
        }

        userService.removeById(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Deleta um Usuário por instancia", method = "DELETE")
    @DeleteMapping("/removeObject")
    public ResponseEntity<Void> deleteByInstance(@RequestBody UserDTO userDTO) {
        if (!userService.existsById(userDTO.getId())) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found");
        }

        userService.removeByInstance(UserDTO.toEntity(userDTO));
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Lista todos dos Usuários paginados", method = "GET")
    @GetMapping("paged")
    public ResponseEntity<Page<UserDTO>> findAllPaged(Pageable pageable) {
        return ResponseEntity.ok(
                userService.findAllPaged(pageable).map(UserDTO::fromEntity));
    }

}
