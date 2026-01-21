package org.bot;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoSQLite {

    // 📌 Caminho explícito (mais seguro em servidor)
    private static final String URL = "jdbc:sqlite:./data/bot_francine.db";

    private ConexaoSQLite() {
        // impede new
    }

    public static Connection conectar() {
        try {
            return DriverManager.getConnection(URL);
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao conectar no banco SQLite", e);
        }
    }
}
