package com.inova.saude.dao;

import com.inova.saude.model.ServicoLocal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ServicoLocalDAO {

    public void salvar(ServicoLocal servico) {
        String sql;
        if (servico.getId() == 0) {
            sql = "INSERT INTO servico_local (nome, endereco, telefone, tipo_servico) VALUES (?, ?, ?, ?)";
        } else {
            sql = "UPDATE servico_local SET nome = ?, endereco = ?, telefone = ?, tipo_servico = ? WHERE id = ?";
        }

        Connection conn = null;
        PreparedStatement stmt = null;

        try {
            conn = ConexaoBD.getInstance().getConnection();
            stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            stmt.setString(1, servico.getNome());
            stmt.setString(2, servico.getEndereco());
            stmt.setString(3, servico.getTelefone());
            stmt.setString(4, servico.getTipoServico());

            if (servico.getId() != 0) {
                stmt.setInt(5, servico.getId());
            }

            stmt.executeUpdate();

            if (servico.getId() == 0) {
                ResultSet rs = stmt.getGeneratedKeys();
                if (rs.next()) {
                    servico.setId(rs.getInt(1));
                }
            }
            System.out.println("Serviço Local salvo com sucesso!");

        } catch (SQLException e) {
            System.err.println("Erro ao salvar ServicoLocal: " + e.getMessage());
        } finally {
            ConexaoBD.closeConnection(conn);
        }
    }

    public List<ServicoLocal> buscarTodos() {
        String sql = "SELECT * FROM servico_local";
        List<ServicoLocal> lista = new ArrayList<>();
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = ConexaoBD.getInstance().getConnection();
            stmt = conn.prepareStatement(sql);
            rs = stmt.executeQuery();

            while (rs.next()) {
                ServicoLocal servico = new ServicoLocal(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getString("endereco"),
                        rs.getString("telefone"),
                        rs.getString("tipo_servico")
                );
                lista.add(servico);
            }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar todos os ServicosLocais: " + e.getMessage());
        } finally {
            ConexaoBD.closeConnection(conn);
        }
        return lista;
    }

    public List<ServicoLocal> buscarPorTipo(String tipo) {
        String sql = "SELECT * FROM servico_local WHERE tipo_servico LIKE ?";
        List<ServicoLocal> lista = new ArrayList<>();
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = ConexaoBD.getInstance().getConnection();
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, "%" + tipo + "%");
            rs = stmt.executeQuery();

            while (rs.next()) {
                ServicoLocal servico = new ServicoLocal(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getString("endereco"),
                        rs.getString("telefone"),
                        rs.getString("tipo_servico")
                );
                lista.add(servico);
            }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar ServicosLocais por tipo: " + e.getMessage());
        } finally {
            ConexaoBD.closeConnection(conn);
        }
        return lista;
    }
}
