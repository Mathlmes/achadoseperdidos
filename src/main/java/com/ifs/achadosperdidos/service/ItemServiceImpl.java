package com.ifs.achadosperdidos.service;

import com.ifs.achadosperdidos.dto.ItemRequestDTO;
import com.ifs.achadosperdidos.dto.ItemResponseDTO;
import com.ifs.achadosperdidos.exception.ResourceNotFoundException;
import com.ifs.achadosperdidos.mapper.ItemMapper;
import com.ifs.achadosperdidos.model.CategoriaItem;
import com.ifs.achadosperdidos.model.Item;
import com.ifs.achadosperdidos.model.StatusItem;
import com.ifs.achadosperdidos.model.TipoItem;
import com.ifs.achadosperdidos.repository.ItemRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ItemServiceImpl implements ItemService {

    private final ItemRepository itemRepository;
    private final ItemMapper itemMapper;

    @Override
    @Transactional
    public ItemResponseDTO criar(ItemRequestDTO dto) {
        Item item = itemMapper.toEntity(dto);
        item.setStatus(StatusItem.ABERTO);
        return itemMapper.toResponseDTO(itemRepository.save(item));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ItemResponseDTO> listarTodos() {
        return itemRepository.findAllByOrderByCreatedAtDesc()
                .stream()
                .map(itemMapper::toResponseDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ItemResponseDTO buscarPorId(Long id) {
        return itemMapper.toResponseDTO(buscarEntidadePorId(id));
    }

    @Override
    @Transactional
    public ItemResponseDTO atualizar(Long id, ItemRequestDTO dto) {
        Item item = buscarEntidadePorId(id);
        itemMapper.updateEntityFromDTO(dto, item);
        return itemMapper.toResponseDTO(itemRepository.save(item));
    }

    @Override
    @Transactional
    public void excluir(Long id) {
        Item item = buscarEntidadePorId(id);
        itemRepository.delete(item);
    }

    @Override
    @Transactional
    public ItemResponseDTO marcarComoResolvido(Long id) {
        Item item = buscarEntidadePorId(id);
        item.setStatus(StatusItem.RESOLVIDO);
        return itemMapper.toResponseDTO(itemRepository.save(item));
    }

    @Override
    @Transactional
    public ItemResponseDTO reabrir(Long id) {
        Item item = buscarEntidadePorId(id);
        item.setStatus(StatusItem.ABERTO);
        return itemMapper.toResponseDTO(itemRepository.save(item));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ItemResponseDTO> filtrar(TipoItem tipo, CategoriaItem categoria, StatusItem status, String termo) {
        return itemRepository.filtrar(tipo, categoria, status, termo)
                .stream()
                .map(itemMapper::toResponseDTO)
                .toList();
    }

    private Item buscarEntidadePorId(Long id) {
        return itemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Item nao encontrado com id: " + id));
    }
}
