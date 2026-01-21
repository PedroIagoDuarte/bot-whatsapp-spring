package org.bot;

import java.net.URI;
import java.net.http.*;

public class WhatsAppSender {

    private static final String TOKEN = "SEU_TOKEN";
    private static final String PHONE_NUMBER_ID = "SEU_PHONE_NUMBER_ID";

    public static void enviarMensagem(String numero, String texto) {

        String json = """
        {
          "messaging_product": "whatsapp",
          "to": "%s",
          "type": "text",
          "text": { "body": "%s" }
        }
        """.formatted(numero, texto.replace("\"", "\\\""));

        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("https://graph.facebook.com/v18.0/"
                            + PHONE_NUMBER_ID + "/messages"))
                    .header("Authorization", "Bearer " + TOKEN)
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(json))
                    .build();

            HttpClient.newHttpClient().send(request, HttpResponse.BodyHandlers.ofString());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
