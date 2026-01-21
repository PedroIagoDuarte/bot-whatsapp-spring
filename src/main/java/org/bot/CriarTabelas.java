package org.bot;

import java.sql.Connection;
import java.sql.Statement;

public class CriarTabelas {

    public static void main(String[] args) {

        String sqlAtendimento = """
            CREATE TABLE IF NOT EXISTS atendimento (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                numero TEXT,
                nome TEXT,
                idade INTEGER,
                cpf TEXT,
                data_nascimento TEXT,
                tipo TEXT,
                status TEXT
            );
        """;

        try (Connection conn = ConexaoSQLite.conectar();
             Statement stmt = conn.createStatement()) {

            stmt.execute(sqlAtendimento);
            System.out.println("✅ Tabela ATENDIMENTO criada/atualizada com sucesso!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
