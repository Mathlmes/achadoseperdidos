package com.ifs.achadosperdidos.repository;

import com.ifs.achadosperdidos.model.Item;
import com.ifs.achadosperdidos.model.CategoriaItem;
import com.ifs.achadosperdidos.model.StatusItem;
import com.ifs.achadosperdidos.model.TipoItem;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ItemRepository extends JpaRepository<Item, Long> {

    List<Item> findAllByOrderByCreatedAtDesc();

    @Query("""
            select i from Item i
            where (:tipo is null or i.tipo = :tipo)
              and (:categoria is null or i.categoria = :categoria)
              and (:status is null or i.status = :status)
              and (
                    :termo is null
                    or trim(:termo) = ''
                    or lower(i.titulo) like lower(concat('%', trim(:termo), '%'))
                    or lower(i.descricao) like lower(concat('%', trim(:termo), '%'))
                    or lower(i.local) like lower(concat('%', trim(:termo), '%'))
                  )
            order by i.createdAt desc
            """)
    List<Item> filtrar(
            @Param("tipo") TipoItem tipo,
            @Param("categoria") CategoriaItem categoria,
            @Param("status") StatusItem status,
            @Param("termo") String termo
    );
}
