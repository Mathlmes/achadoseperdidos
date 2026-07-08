package com.ifs.achadosperdidos.service;

import com.ifs.achadosperdidos.dto.ItemRequestDTO;
import com.ifs.achadosperdidos.dto.ItemResponseDTO;
import com.ifs.achadosperdidos.model.CategoriaItem;
import com.ifs.achadosperdidos.model.StatusItem;
import com.ifs.achadosperdidos.model.TipoItem;
import com.ifs.achadosperdidos.model.Usuario;
import java.util.List;

public interface ItemService {

    ItemResponseDTO criar(ItemRequestDTO dto, Usuario usuarioLogado);

    List<ItemResponseDTO> listarTodos();

    ItemResponseDTO buscarPorId(Long id);

    ItemResponseDTO atualizar(Long id, ItemRequestDTO dto, Usuario usuarioLogado);

    void excluir(Long id);

    ItemResponseDTO marcarComoResolvido(Long id);

    ItemResponseDTO reabrir(Long id);

    List<ItemResponseDTO> filtrar(TipoItem tipo, CategoriaItem categoria, StatusItem status, String termo);
}
