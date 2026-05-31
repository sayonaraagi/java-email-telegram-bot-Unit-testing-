package email;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

class EmailValidatorTest {

    private EmailValidator ev;

    @BeforeEach
    void setUp() {
        ev = new EmailValidator();
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "alex@mail.ru",               // Классический простой email
            "john.doe@gmail.com",         // Корректное использование точки в имени
            "user_name@company.co.uk",    // Подчеркивание в имени и двойной домен (.co.uk)
            "UsEr@domain.com",            // Разный регистр (UsEr) — должен распознаваться нормально
            "clean.code+test@gmail.com",  // Знак плюс (+) разрешен стандартами в имени
            "ada@gmail.com"               // Короткое имя из 3 букв — полностью валидно
    })
    @DisplayName("Проверка пачки корректных email")
    void testMultipleValidEmails(String email) {
        assertTrue(ev.isValidEmail(email), "Этот email должен быть валидным: " + email);
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "plainaddress",            // Ошибка: вообще нет символа '@' и доменной части
            "@missinguser.com",        // Ошибка: пустая локальная часть (нет имени перед '@')
            "user@.com",               // Ошибка: пропущено имя домена (сразу идет точка с зоной)
            "user@namestring",         // Ошибка: нет доменной зоны первого уровня (например, .com или .ru)
            "user@domain..com",        // Ошибка: две точки подряд в доменной части запрещены
            "user spaces@domain.com",  // Ошибка: пробелы внутри email категорически запрещены
            "adα@gmail.com"            // Ошибка: греческая буква 'α' (альфа) — не-ASCII символ
    })
    @DisplayName("Проверка пачки некорректных email")
    void testMultipleInvalidEmails(String email) {
        assertFalse(ev.isValidEmail(email), "Этот email НЕ должен быть валидным: " + email);
    }
}