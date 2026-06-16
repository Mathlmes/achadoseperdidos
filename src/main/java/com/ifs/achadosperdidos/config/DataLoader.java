package com.ifs.achadosperdidos.config;

import com.ifs.achadosperdidos.model.CategoriaItem;
import com.ifs.achadosperdidos.model.Item;
import com.ifs.achadosperdidos.model.StatusItem;
import com.ifs.achadosperdidos.model.TipoItem;
import com.ifs.achadosperdidos.repository.ItemRepository;
import java.time.LocalDate;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final ItemRepository itemRepository;

    @Override
    public void run(String... args) {
        if (itemRepository.count() > 0) {
            return;
        }

        List<Item> itens = List.of(
                Item.builder()
                        .titulo("Carteira preta encontrada")
                        .tipo(TipoItem.ACHADO)
                        .categoria(CategoriaItem.DOCUMENTOS)
                        .local("Biblioteca")
                        .dataOcorrido(LocalDate.of(2026, 6, 15))
                        .nomeContato("Matheus")
                        .telefoneContato("79999999999")
                        .descricao("Carteira preta encontrada proximo a biblioteca do campus.")
                        .status(StatusItem.ABERTO)
                        .build(),
                Item.builder()
                        .titulo("Fone de ouvido perdido")
                        .tipo(TipoItem.PERDIDO)
                        .categoria(CategoriaItem.ELETRONICOS)
                        .local("Laboratorio de informatica")
                        .dataOcorrido(LocalDate.of(2026, 6, 14))
                        .nomeContato("Gustavo")
                        .telefoneContato("79988888888")
                        .descricao("Fone bluetooth preto perdido no laboratorio.")
                        .status(StatusItem.ABERTO)
                        .build(),
                Item.builder()
                        .titulo("Chave encontrada")
                        .tipo(TipoItem.ACHADO)
                        .categoria(CategoriaItem.CHAVES)
                        .local("Cantina")
                        .dataOcorrido(LocalDate.of(2026, 6, 13))
                        .nomeContato("Matheus")
                        .telefoneContato("79977777777")
                        .descricao("Chave com chaveiro azul encontrada perto da cantina.")
                        .status(StatusItem.ABERTO)
                        .build(),
                Item.builder()
                        .titulo("Garrafa perdida")
                        .tipo(TipoItem.PERDIDO)
                        .categoria(CategoriaItem.OUTROS)
                        .local("Sala de aula")
                        .dataOcorrido(LocalDate.of(2026, 6, 12))
                        .nomeContato("Gustavo")
                        .telefoneContato("79966666666")
                        .descricao("Garrafa de agua transparente esquecida na sala.")
                        .status(StatusItem.ABERTO)
                        .build()
        );

        itemRepository.saveAll(itens);
    }
}
