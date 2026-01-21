package org.bot;

import java.sql.Connection;
import java.util.Scanner;

public class Bot {

    private final Scanner leia = new Scanner(System.in);

    public void iniciar() {

        System.out.println("Olá, aqui é a Ana! Secretaria virtual da Dra.Francine, para dar continuidade no atendimento preencha as informações a seguir!");

        // 1️⃣ Coleta dados do paciente
        Paciente paciente = perguntarDados();

        // 2️⃣ Exibe confirmação
        System.out.println("\nOlá " + paciente.getNome());
        System.out.println("Idade: " + paciente.getIdade());
        System.out.println("CPF: " + paciente.getCpf());
        System.out.println("Nascimento: " + paciente.getDataNascimento());

        // 3️⃣ Escolha do serviço
        System.out.println("\nQual atendimento deseja?");
        System.out.println("(1) Marcar consulta");
        System.out.println("(2) Encerrar");

        int opcao = leia.nextInt();
        leia.nextLine();

        if (opcao == 1) {
            salvarConsulta(paciente);
        } else {
            System.out.println("Atendimento encerrado.");
        }
    }

    private void salvarConsulta(Paciente paciente) {

        Atendimento atendimento = new Atendimento();
        atendimento.setNome(paciente.getNome());
        atendimento.setCpf(paciente.getCpf());
        atendimento.setTipo("CONSULTA");
        atendimento.setStatus("AGUARDANDO_ATENDENTE");

        Connection conn = ConexaoSQLite.conectar();
        AtendimentoDAO dao = new AtendimentoDAO(conn);
        dao.salvar(atendimento);


        System.out.println(
                "\n✅ Consulta solicitada!\n" +
                        "🧑‍⚕️ Um atendente irá falar com você em instantes."
        );
    }

    private Paciente perguntarDados() {

        Paciente p = new Paciente();

        System.out.print("Nome: ");
        p.setNome(leia.nextLine());

        System.out.print("Idade: ");
        p.setIdade(leia.nextInt());
        leia.nextLine();

        System.out.print("CPF: ");
        p.setCpf(leia.nextLine());

        System.out.print("Data de nascimento: ");
        p.setDataNascimento(leia.nextLine());

        return p;
    }
}
