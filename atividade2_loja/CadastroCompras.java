package JDBC_1Pratica.atividade2_loja;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class CadastroCompras {

    // Mudamos o nome do banco para simular uma loja virtual (ex: loja_online)
    private static final String URL = "jdbc:mysql://localhost:3306/loja_online";
    private static final String USER = "root";
    private static final String PASSWORD = ""; // Coloque a senha do seu MySQL

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        // 1. Lendo os dados da Compra Online
        System.out.println("=== SISTEMA DE COMPRAS ONLINE ===");

        System.out.print("Digite o nome do cliente: ");
        String cliente = teclado.nextLine();

        System.out.print("Digite o nome do produto: ");
        String produto = teclado.nextLine();

        System.out.print("Digite o valor unitário: ");
        double valor = teclado.nextDouble();

        System.out.print("Digite a quantidade comprada: ");
        int quantidade = teclado.nextInt();

        // Variáveis do JDBC declaradas fora do try para podermos fechar no finally
        Connection conn = null;
        Statement stmt = null;

        try {
            // 2. Abrindo a conexão com o banco
            conn = DriverManager.getConnection(URL, USER, PASSWORD);

            // 3. Criando o Statement para enviar o comando
            stmt = conn.createStatement();

            // 4. Montando a String SQL com concatenação (+)
            // Lembrete: Textos (cliente e produto) levam aspas simples '...'
            // Números (valor e quantidade) vão direto!
            String sql = "INSERT INTO Pedidos (cliente, produto, valor, quantidade) VALUES ("
                    + "'" + cliente + "', "
                    + "'" + produto + "', "
                    + valor + ", "
                    + quantidade + ")";

            // 5. Executando o comando no banco
            int linhasAfetadas = stmt.executeUpdate(sql);

            if (linhasAfetadas > 0) {
                System.out.println("\n Sucesso: A compra do cliente '" + cliente + "' foi registrada!");
            }

        } catch (SQLException e) {
            System.err.println("\n Erro no banco de dados: " + e.getMessage());
        } finally {
            // 6. Fechando as conexões passo a passo
            try {
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                System.err.println("Erro ao fechar conexões: " + e.getMessage());
            }
            teclado.close();
        }
    }
}