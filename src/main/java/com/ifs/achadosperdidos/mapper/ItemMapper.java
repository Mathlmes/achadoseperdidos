package com.ifs.achadosperdidos.mapper;

import com.ifs.achadosperdidos.dto.ItemRequestDTO;
import com.ifs.achadosperdidos.dto.ItemResponseDTO;
import com.ifs.achadosperdidos.model.Item;
import org.springframework.stereotype.Component;

@Component
public class ItemMapper {

    public Item toEntity(ItemRequestDTO dto) {
        return Item.builder()
                .titulo(dto.titulo())
                .descricao(dto.descricao())
                .tipo(dto.tipo())
                .categoria(dto.categoria())
                .local(dto.local())
                .dataOcorrido(dto.dataOcorrido())
                .nomeContato(dto.nomeContato())
                .telefoneContato(dto.telefoneContato())
                .imagemUrl(dto.imagemUrl())
                .observacao(dto.observacao())
                .build();
    }

    public ItemResponseDTO toResponseDTO(Item item) {
        return new ItemResponseDTO(
                item.getId(),
                item.getTitulo(),
                item.getDescricao(),
                item.getTipo(),
                item.getCategoria(),
                item.getLocal(),
                item.getDataOcorrido(),
                item.getStatus(),
                item.getNomeContato(),
                item.getTelefoneContato(),
                item.getImagemUrl(),
                item.getObservacao(),
                item.getUsuario() == null ? null : item.getUsuario().getId(),
                item.getUsuario() == null ? null : item.getUsuario().getNome(),
                item.getCreatedAt(),
                item.getUpdatedAt()
        );
    }

    public void updateEntityFromDTO(ItemRequestDTO dto, Item item) {
        item.setTitulo(dto.titulo());
        item.setDescricao(dto.descricao());
        item.setTipo(dto.tipo());
        item.setCategoria(dto.categoria());
        item.setLocal(dto.local());
        item.setDataOcorrido(dto.dataOcorrido());
        item.setNomeContato(dto.nomeContato());
        item.setTelefoneContato(dto.telefoneContato());
        item.setImagemUrl(dto.imagemUrl());
        item.setObservacao(dto.observacao());
    }
}
