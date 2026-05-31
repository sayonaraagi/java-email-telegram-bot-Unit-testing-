package email;

import org.telegram.telegrambots.longpolling.util.LongPollingSingleThreadUpdateConsumer;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.meta.generics.TelegramClient;

public class EmailTelegramBot implements LongPollingSingleThreadUpdateConsumer {

    private final TelegramClient telegramClient;
    private final EmailValidator emailValidator;

    public EmailTelegramBot(TelegramClient telegramClient) {
        this.telegramClient = telegramClient;
        this.emailValidator = new EmailValidator();
    }

    @Override
    public void consume(Update update) {
        if (update.hasMessage() && update.getMessage().hasText()) {
            String messageText = update.getMessage().getText();
            long chatId = update.getMessage().getChatId();

            if (messageText.equals("/start")) {
                sendText(chatId, "Привет! Отправь мне email для проверки.");
                return;
            }

            boolean isValid = emailValidator.isValidEmail(messageText);

            String response = isValid
                    ? "Email [" + messageText + "] валиден!"
                    : "Email [" + messageText + "] невалиден.";

            sendText(chatId, response);
        }
    }

    private void sendText(long chatId, String text) {
        SendMessage message = SendMessage.builder()
                .chatId(chatId)
                .text(text)
                .build();
        try {
            telegramClient.execute(message);
        } catch (TelegramApiException e) {
            e.printStackTrace();
        }
    }
}