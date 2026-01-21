package org.bot;

import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class WhatsAppService {

    public static void enviarMensagem(String numero, String mensagem) {
        try {
            String phoneNumberId = WhatsAppConfig.getPhoneNumberId();
            String accessToken  = WhatsAppConfig.getAccessToken();

            if (phoneNumberId == null || accessToken == null) {
                throw new RuntimeException("Variáveis de ambiente não configuradas");
            }

            URL url = new URL(
                    "https://graph.facebook.com/v18.0/"
                            + phoneNumberId
                            + "/messages"
            );

            HttpURLConnection conn = (HttpURLConnection) url.openConnection();

            conn.setRequestMethod("POST");
            conn.setRequestProperty(
                    "Authorization",
                    "Bearer " + accessToken
            );
            conn.setRequestProperty(
                    "Content-Type",
                    "application/json"
            );
            conn.setDoOutput(true);

            String body = """
                {
                  "messaging_product": "whatsapp",
                  "to": "%s",
                  "type": "text",
                  "text": {
                    "body": "%s"
                  }
                }
                """.formatted(numero, mensagem);

            conn.getOutputStream()
                    .write(body.getBytes(StandardCharsets.UTF_8));

            conn.getInputStream(); // dispara envio

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
