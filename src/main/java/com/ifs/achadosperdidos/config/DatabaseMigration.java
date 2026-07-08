package com.ifs.achadosperdidos.config;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@Order(Ordered.HIGHEST_PRECEDENCE)
@RequiredArgsConstructor
public class DatabaseMigration implements CommandLineRunner {

    private static final String CURSO_PADRAO = "SISTEMAS_DE_INFORMACAO";

    private final JdbcTemplate jdbcTemplate;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        migrarUsuarios();
        migrarItens();
    }

    private void migrarUsuarios() {
        if (!tabelaExiste("usuarios")) {
            return;
        }

        if (!colunaExiste("usuarios", "curso")) {
            jdbcTemplate.execute("alter table usuarios add column curso varchar(40)");
        }

        jdbcTemplate.update("update usuarios set curso = ? where curso is null", CURSO_PADRAO);
        jdbcTemplate.execute("alter table usuarios alter column curso set not null");
    }

    private void migrarItens() {
        if (!tabelaExiste("itens") || !tabelaExiste("usuarios")) {
            return;
        }

        if (!colunaExiste("itens", "usuario_id")) {
            jdbcTemplate.execute("alter table itens add column usuario_id bigint");
        }

        Long adminId = buscarOuCriarAdminInicial();
        jdbcTemplate.update("update itens set usuario_id = ? where usuario_id is null", adminId);
        jdbcTemplate.execute("alter table itens alter column usuario_id set not null");
    }

    private Long buscarOuCriarAdminInicial() {
        Long adminId = buscarAdminInicial();
        if (adminId != null) {
            return adminId;
        }

        jdbcTemplate.update(
                """
                        insert into usuarios (ativo, created_at, curso, email, nome, perfil, senha, updated_at)
                        values (true, now(), ?, 'admin@achadosperdidos.com', 'Administrador', 'ADMIN', ?, now())
                        """,
                CURSO_PADRAO,
                passwordEncoder.encode("admin123")
        );
        return buscarAdminInicial();
    }

    private Long buscarAdminInicial() {
        List<Long> ids = jdbcTemplate.queryForList(
                "select id from usuarios where lower(email) = 'admin@achadosperdidos.com'",
                Long.class
        );
        return ids.isEmpty() ? null : ids.get(0);
    }

    private boolean tabelaExiste(String tabela) {
        Integer count = jdbcTemplate.queryForObject(
                """
                        select count(*)
                        from information_schema.tables
                        where table_schema = current_schema()
                          and table_name = ?
                        """,
                Integer.class,
                tabela
        );
        return count != null && count > 0;
    }

    private boolean colunaExiste(String tabela, String coluna) {
        Integer count = jdbcTemplate.queryForObject(
                """
                        select count(*)
                        from information_schema.columns
                        where table_schema = current_schema()
                          and table_name = ?
                          and column_name = ?
                        """,
                Integer.class,
                tabela,
                coluna
        );
        return count != null && count > 0;
    }
}
