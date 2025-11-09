package com.inova.saude.dao;

import com.inova.saude.model.InformacaoSaude;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class InformacaoSaudeDAO {

    public void salvar(InformacaoSaude info) {
        String sql;
        if (info.getId() == 0) {
            sql = "INSERT INTO informacao_saude (titulo, conteudo, topico) VALUES (?, ?, ?)";
        } else {
            sql = "UPDATE informacao_saude SET titulo = ?, conteudo = ?, topico = ? WHERE id = ?";
        }

        Connection conn = null;
        PreparedStatement stmt = null;

        try {
            conn = ConexaoBD.getInstance().getConnection();
            stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            stmt.setString(1, info.getTitulo());
            stmt.setString(2, info.getConteudo());
            stmt.setString(3, info.getTopico());

            if (info.getId() != 0) {
                stmt.setInt(4, info.getId());
            }

            stmt.executeUpdate();

            if (info.getId() == 0) {
                ResultSet rs = stmt.getGeneratedKeys();
                if (rs.next()) {
                    info.setId(rs.getInt(1));
                }
            }
            System.out.println("Informação de Saúde salva com sucesso!");

        } catch (SQLException e) {
            System.err.println("Erro ao salvar InformacaoSaude: " + e.getMessage());
        } finally {
            ConexaoBD.closeConnection(conn);
        }
    }

    public List<InformacaoSaude> buscarTodos() {
        String sql = "SELECT * FROM informacao_saude";
        List<InformacaoSaude> lista = new ArrayList<>();
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = ConexaoBD.getInstance().getConnection();
            stmt = conn.prepareStatement(sql);
            rs = stmt.executeQuery();

            while (rs.next()) {
                InformacaoSaude info = new InformacaoSaude(
                        rs.getInt("id"),
                        rs.getString("titulo"),
                        rs.getString("conteudo"),
                        rs.getString("topico")
                );
                lista.add(info);
            }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar todas as InformacoesSaude: " + e.getMessage());
        } finally {
            ConexaoBD.closeConnection(conn);
        }
        return lista;
    }

    public List<InformacaoSaude> buscarPorTopico(String topico) {
        String sql = "SELECT * FROM informacao_saude WHERE topico LIKE ?";
        List<InformacaoSaude> lista = new ArrayList<>();
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = ConexaoBD.getInstance().getConnection();
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, "%" + topico + "%");
            rs = stmt.executeQuery();

            while (rs.next()) {
                InformacaoSaude info = new InformacaoSaude(
                        rs.getInt("id"),
                        rs.getString("titulo"),
                        rs.getString("conteudo"),
                        rs.getString("topico")
                );
                lista.add(info);
            }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar InformacoesSaude por tópico: " + e.getMessage());
        } finally {
            ConexaoBD.closeConnection(conn);
        }
        return lista;
    }
}
