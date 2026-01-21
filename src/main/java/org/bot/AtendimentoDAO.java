package org.bot;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AtendimentoDAO {

    private Connection conn;

    public AtendimentoDAO(Connection conn) {
        this.conn = conn;
    }

    // ===============================
    // SALVAR NOVO ATENDIMENTO
    // ===============================
    public void salvar(Atendimento atendimento) {

        String sql = """
            INSERT INTO atendimento
            (numero, nome, idade, cpf, data_nascimento, tipo, status)
            VALUES (?, ?, ?, ?, ?, ?, ?)
        """;

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, atendimento.getNumero());
            stmt.setString(2, atendimento.getNome());
            stmt.setInt(3, atendimento.getIdade());
            stmt.setString(4, atendimento.getCpf());
            stmt.setString(5, atendimento.getDataNascimento());
            stmt.setString(6, atendimento.getTipo());
            stmt.setString(7, atendimento.getStatus());

            stmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ===============================
    // BUSCAR ATENDIMENTO PELO NÚMERO
    // ===============================
    public Atendimento buscarPorNumero(String numero) {

        String sql = """
            SELECT * FROM atendimento
            WHERE numero = ?
            AND status != 'FINALIZADO'
            ORDER BY id DESC
            LIMIT 1
        """;

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, numero);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Atendimento atendimento = new Atendimento();

                atendimento.setId(rs.getInt("id"));
                atendimento.setNumero(rs.getString("numero"));
                atendimento.setNome(rs.getString("nome"));
                atendimento.setIdade(rs.getInt("idade"));
                atendimento.setCpf(rs.getString("cpf"));
                atendimento.setDataNascimento(rs.getString("data_nascimento"));
                atendimento.setTipo(rs.getString("tipo"));
                atendimento.setStatus(rs.getString("status"));

                return atendimento;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    // ===============================
    // ATUALIZAR ATENDIMENTO
    // ===============================
    public void atualizar(Atendimento atendimento) {

        String sql = """
            UPDATE atendimento
            SET nome = ?,
                idade = ?,
                cpf = ?,
                data_nascimento = ?,
                tipo = ?,
                status = ?
            WHERE id = ?
        """;

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, atendimento.getNome());
            stmt.setInt(2, atendimento.getIdade());
            stmt.setString(3, atendimento.getCpf());
            stmt.setString(4, atendimento.getDataNascimento());
            stmt.setString(5, atendimento.getTipo());
            stmt.setString(6, atendimento.getStatus());
            stmt.setInt(7, atendimento.getId());

            stmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
