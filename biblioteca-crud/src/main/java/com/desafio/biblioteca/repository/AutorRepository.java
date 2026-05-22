package com.desafio.biblioteca.repository;

import com.desafio.biblioteca.config.DatabaseConnection;
import com.desafio.biblioteca.model.Autor;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AutorRepository {

    public void cadastrar(Autor autor) {
        String sql = "INSERT INTO autores (nome, nacionalidade) VALUES (?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, autor.getNome());
            stmt.setString(2, autor.getNacionalidade());
            stmt.executeUpdate();

            System.out.println("Autor cadastrado com sucesso!");
        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar autor: " + e.getMessage());
        }
    }

    public List<Autor> listar() {
        List<Autor> autores = new ArrayList<>();
        String sql = "SELECT * FROM autores ORDER BY id";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Autor autor = new Autor(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getString("nacionalidade")
                );
                autores.add(autor);
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar autores: " + e.getMessage());
        }

        return autores;
    }

    public boolean existePorId(int id) {
        String sql = "SELECT id FROM autores WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            System.out.println("Erro ao verificar autor: " + e.getMessage());
            return false;
        }
    }

    public void atualizar(Autor autor) {
        String sql = "UPDATE autores SET nome = ?, nacionalidade = ? WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, autor.getNome());
            stmt.setString(2, autor.getNacionalidade());
            stmt.setInt(3, autor.getId());

            int linhas = stmt.executeUpdate();

            if (linhas > 0) {
                System.out.println("Autor atualizado com sucesso!");
            } else {
                System.out.println("Autor não encontrado.");
            }
        } catch (SQLException e) {
            System.out.println("Erro ao atualizar autor: " + e.getMessage());
        }
    }

    public void excluir(int id) {
        String sql = "DELETE FROM autores WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            int linhas = stmt.executeUpdate();

            if (linhas > 0) {
                System.out.println("Autor excluído com sucesso!");
            } else {
                System.out.println("Autor não encontrado.");
            }
        } catch (SQLException e) {
            System.out.println("Erro ao excluir autor: " + e.getMessage());
        }
    }
}
