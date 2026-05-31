package email;

import org.telegram.telegrambots.client.okhttp.OkHttpTelegramClient;
import org.telegram.telegrambots.longpolling.TelegramBotsLongPollingApplication;
import org.telegram.telegrambots.meta.generics.TelegramClient;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Main {
    public static void main(String[] args) {
        Properties properties = new Properties();
        String botToken = null;

        try {
            properties.load(new FileInputStream("config.properties"));
            botToken = properties.getProperty("bot.token");
        } catch (IOException e) {
            System.err.println("Не удалось найти или прочитать файл config.properties!");
            System.err.println("Создайте файл config.properties в корне проекта и запишите туда: bot.token=ваш_токен");
            return; // Останавливаем программу, так как без токена запускаться нет смысла
        }

        if (botToken == null || botToken.trim().isEmpty()) {
            System.err.println("Токен в файле config.properties пустой или отсутствует!");
            return;
        }

        TelegramClient telegramClient = new OkHttpTelegramClient(botToken);
        EmailTelegramBot bot = new EmailTelegramBot(telegramClient);

        try {
            TelegramBotsLongPollingApplication botsApplication = new TelegramBotsLongPollingApplication();
            botsApplication.registerBot(botToken, bot);

            System.out.println("Бот успешно запущен (токен загружен скрытно)!");
            Thread.currentThread().join();

        } catch (Exception e) {
            System.err.println("Ошибка при запуске бота: " + e.getMessage());
            e.printStackTrace();
        }
    }
}