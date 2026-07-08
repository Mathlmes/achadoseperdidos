package com.ifs.achadosperdidos.service;

import com.ifs.achadosperdidos.dto.ItemRequestDTO;
import com.ifs.achadosperdidos.dto.ItemResponseDTO;
import com.ifs.achadosperdidos.exception.ResourceNotFoundException;
import com.ifs.achadosperdidos.mapper.ItemMapper;
import com.ifs.achadosperdidos.model.CategoriaItem;
import com.ifs.achadosperdidos.model.Item;
import com.ifs.achadosperdidos.model.PerfilUsuario;
import com.ifs.achadosperdidos.model.StatusItem;
import com.ifs.achadosperdidos.model.TipoItem;
import com.ifs.achadosperdidos.model.Usuario;
import com.ifs.achadosperdidos.repository.ItemRepository;
import jakarta.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ItemServiceImpl implements ItemService {

    private final ItemRepository itemRepository;
    private final ItemMapper itemMapper;

    @Override
    @Transactional
    public ItemResponseDTO criar(ItemRequestDTO dto, Usuario usuarioLogado) {
        Item item = itemMapper.toEntity(dto);
        item.setUsuario(usuarioLogado);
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
    public ItemResponseDTO atualizar(Long id, ItemRequestDTO dto, Usuario usuarioLogado) {
        Item item = buscarEntidadePorId(id);
        validarPermissaoDeEdicao(item, usuarioLogado);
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
        Specification<Item> specification = montarSpecificationDeFiltros(tipo, categoria, status, termo);

        return itemRepository.findAll(specification, Sort.by(Sort.Direction.DESC, "createdAt"))
                .stream()
                .map(itemMapper::toResponseDTO)
                .toList();
    }

    private Specification<Item> montarSpecificationDeFiltros(
            TipoItem tipo,
            CategoriaItem categoria,
            StatusItem status,
            String termo
    ) {
        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (tipo != null) {
                predicates.add(criteriaBuilder.equal(root.get("tipo"), tipo));
            }

            if (categoria != null) {
                predicates.add(criteriaBuilder.equal(root.get("categoria"), categoria));
            }

            if (status != null) {
                predicates.add(criteriaBuilder.equal(root.get("status"), status));
            }

            if (termo != null && !termo.isBlank()) {
                String termoLike = "%" + termo.trim().toLowerCase() + "%";
                predicates.add(criteriaBuilder.or(
                        criteriaBuilder.like(criteriaBuilder.lower(root.get("titulo")), termoLike),
                        criteriaBuilder.like(criteriaBuilder.lower(root.get("descricao")), termoLike),
                        criteriaBuilder.like(criteriaBuilder.lower(root.get("local")), termoLike)
                ));
            }

            return criteriaBuilder.and(predicates.toArray(Predicate[]::new));
        };
    }

    private Item buscarEntidadePorId(Long id) {
        return itemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Item nao encontrado com id: " + id));
    }

    private void validarPermissaoDeEdicao(Item item, Usuario usuarioLogado) {
        if (usuarioLogado == null) {
            throw new AccessDeniedException("Usuario nao autenticado");
        }

        boolean admin = usuarioLogado.getPerfil() == PerfilUsuario.ADMIN;
        boolean dono = item.getUsuario() != null && item.getUsuario().getId().equals(usuarioLogado.getId());

        if (!admin && !dono) {
            throw new AccessDeniedException("Voce so pode editar itens criados por voce");
        }
    }
}
