package org.bot;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/webhook")
public class WhatsAppWebhookController {

    private final WhatsAppConfig config;
    private final WhatsAppService whatsAppService;
    private final BotWhatsApp bot;
    private final ObjectMapper mapper = new ObjectMapper();

    public WhatsAppWebhookController(
            WhatsAppConfig config,
            WhatsAppService whatsAppService,
            BotWhatsApp bot
    ) {
        this.config = config;
        this.whatsAppService = whatsAppService;
        this.bot = bot;
    }

    // 🔐 Verificação do webhook (Meta)
    @GetMapping
    public String verificarWebhook(
            @RequestParam("hub.mode") String mode,
            @RequestParam("hub.verify_token") String token,
            @RequestParam("hub.challenge") String challenge
    ) {
        if ("subscribe".equals(mode) && token.equals(config.getVerifyToken())) {
            return challenge;
        }
        return "Token inválido";
    }

    // 📩 Receber mensagens
    @PostMapping
    public void receberMensagem(@RequestBody String payload) {
        try {
            JsonNode root = mapper.readTree(payload);

            JsonNode messages = root
                    .path("entry").get(0)
                    .path("changes").get(0)
                    .path("value")
                    .path("messages");

            if (messages.isMissingNode() || messages.isEmpty()) return;

            JsonNode msg = messages.get(0);

            String texto = msg.path("text").path("body").asText();
            String numero = msg.path("from").asText();

            String resposta = bot.processarMensagem(texto, numero);

            // 🚀 Enviar resposta ao WhatsApp
            whatsAppService.enviarMensagem(numero, resposta);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
