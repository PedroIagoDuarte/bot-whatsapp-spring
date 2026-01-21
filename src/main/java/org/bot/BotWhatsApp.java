package org.bot;

import java.sql.Connection;

import org.springframework.stereotype.Service;

@Service
public class BotWhatsApp {

    /**
     * Processa uma mensagem vinda do WhatsApp
     * @param mensagem Texto enviado pelo usuário
     * @param numero Número do WhatsApp (ex: 554199999999)
     * @return Resposta que deve ser enviada ao usuário
     */
    public String processarMensagem(String mensagem, String numero) {

        // ✅ try-with-resources fecha a conexão automaticamente
        try (Connection conn = ConexaoSQLite.conectar()) {

            AtendimentoDAO dao = new AtendimentoDAO(conn);

            // 1️⃣ Busca atendimento existente pelo número
            Atendimento atendimento = dao.buscarPorNumero(numero);

            // 2️⃣ Se não existir, cria um novo atendimento
            if (atendimento == null) {
                atendimento = new Atendimento();
                atendimento.setNumero(numero);
                atendimento.setStatus("AGUARDANDO_NOME");

                dao.salvar(atendimento);

                return "Olá! 👋 Seja bem-vindo.\nQual é o seu nome?";
            }

            // 3️⃣ Fluxo baseado no status
            switch (atendimento.getStatus()) {

                case "AGUARDANDO_NOME":
                    atendimento.setNome(mensagem);
                    atendimento.setStatus("AGUARDANDO_CPF");
                    dao.atualizar(atendimento);

                    return "Prazer, " + mensagem + " 😊\nAgora informe seu CPF.";

                case "AGUARDANDO_CPF":
                    atendimento.setCpf(mensagem);
                    atendimento.setStatus("AGUARDANDO_SERVICO");
                    dao.atualizar(atendimento);

                    return """
                            Qual atendimento deseja?
                            (1) Marcar consulta
                            (2) Encerrar atendimento
                            """;

                case "AGUARDANDO_SERVICO":
                    if ("1".equals(mensagem)) {
                        atendimento.setTipo("CONSULTA");
                        atendimento.setStatus("AGUARDANDO_ATENDENTE");
                        dao.atualizar(atendimento);

                        return """
                                ✅ Consulta solicitada!
                                🧑‍⚕️ Um atendente irá falar com você em instantes.
                                """;
                    }

                    if ("2".equals(mensagem)) {
                        atendimento.setStatus("FINALIZADO");
                        dao.atualizar(atendimento);

                        return "Atendimento encerrado. Obrigado!";
                    }

                    return "⚠️ Opção inválida. Digite 1 ou 2.";

                case "AGUARDANDO_ATENDENTE":
                    return "🕐 Seu atendimento já foi registrado. Aguarde um atendente.";

                case "FINALIZADO":
                    return "Este atendimento já foi finalizado.";

                default:
                    return "⚠️ Erro interno no atendimento.";
            }

        } catch (Exception e) {
            e.printStackTrace();
            return "⚠️ Ocorreu um erro ao processar sua mensagem. Tente novamente.";
        }
    }
}
