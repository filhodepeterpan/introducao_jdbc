import br.edu.fatecpg.javajdbc.banco.Banco;
import br.edu.fatecpg.javajdbc.model.Curso;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) throws SQLException{
        int escolha = 1;

        try(var connection = Banco.connect()){

            switch(escolha) {
                // Inserir
                case 1:
                    System.out.println("Conexão PostgreSQL feita com sucesso!");
                    var query = "INSERT INTO tb_curso (nome,periodo) VALUES (?,?)";

                    PreparedStatement stmt = connection.prepareStatement(query);

                    stmt.setString(1, "ADS");
                    stmt.setString(2, "Noturno");

                    stmt.execute();
                    break;

                // Listar
                case 2:
                    query = "SELECT * FROM tb_curso";
                    stmt = connection.prepareStatement(query);

                    ResultSet rs = stmt.executeQuery();

                    List<Curso> cursos = new ArrayList<>();

                    while(rs.next()){
                        cursos.add(new Curso(rs.getInt("id"),
                                rs.getString("nome"),
                                rs.getString("periodo")
                        ));
                    }

                    cursos.forEach(System.out::println);
                    break;

                // Atualizar
                case 3:
                    int id = 1;
                    String nome = "Novo nome";
                    String periodo = "Novo período";

                    query = "UPDATE tb_curso SET nome = ?, periodo = ? WHERE id = ?";

                    stmt = connection.prepareStatement(query);

                    stmt.setString(1, nome);
                    stmt.setString(2, periodo);
                    stmt.setInt(3, id);

                    stmt.execute();

                    break;

                // Deletar
                case 4:
                    id = 1;

                    query = "DELETE FROM tb_curso WHERE id = ?";

                    stmt = connection.prepareStatement(query);

                    stmt.setInt(1, id);

                    stmt.execute();

                    break;

            }

        }
        catch (SQLException e){
            System.err.println(e.getMessage());
        }
    }
}