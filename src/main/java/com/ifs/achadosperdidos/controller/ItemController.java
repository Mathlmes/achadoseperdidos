package com.ifs.achadosperdidos.controller;

import com.ifs.achadosperdidos.dto.ItemRequestDTO;
import com.ifs.achadosperdidos.dto.ItemResponseDTO;
import com.ifs.achadosperdidos.model.CategoriaItem;
import com.ifs.achadosperdidos.model.StatusItem;
import com.ifs.achadosperdidos.model.TipoItem;
import com.ifs.achadosperdidos.model.Usuario;
import com.ifs.achadosperdidos.service.ItemService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/itens")
@RequiredArgsConstructor
public class ItemController {

    private final ItemService itemService;

    @PostMapping
    public ResponseEntity<ItemResponseDTO> criar(
            @Valid @RequestBody ItemRequestDTO dto,
            @AuthenticationPrincipal Usuario usuarioLogado
    ) {
        ItemResponseDTO itemCriado = itemService.criar(dto, usuarioLogado);
        return ResponseEntity
                .created(URI.create("/api/itens/" + itemCriado.id()))
                .body(itemCriado);
    }

    @GetMapping
    public ResponseEntity<List<ItemResponseDTO>> listarTodos() {
        return ResponseEntity.ok(itemService.listarTodos());
    }

    @GetMapping("/filtros")
    public ResponseEntity<List<ItemResponseDTO>> filtrar(
            @RequestParam(required = false) TipoItem tipo,
            @RequestParam(required = false) CategoriaItem categoria,
            @RequestParam(required = false) StatusItem status,
            @RequestParam(required = false) String termo
    ) {
        return ResponseEntity.ok(itemService.filtrar(tipo, categoria, status, termo));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ItemResponseDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(itemService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ItemResponseDTO> atualizar(
            @PathVariable Long id,
            @Valid @RequestBody ItemRequestDTO dto,
            @AuthenticationPrincipal Usuario usuarioLogado
    ) {
        return ResponseEntity.ok(itemService.atualizar(id, dto, usuarioLogado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        itemService.excluir(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/resolver")
    public ResponseEntity<ItemResponseDTO> marcarComoResolvido(@PathVariable Long id) {
        return ResponseEntity.ok(itemService.marcarComoResolvido(id));
    }

    @PatchMapping("/{id}/reabrir")
    public ResponseEntity<ItemResponseDTO> reabrir(@PathVariable Long id) {
        return ResponseEntity.ok(itemService.reabrir(id));
    }
}
