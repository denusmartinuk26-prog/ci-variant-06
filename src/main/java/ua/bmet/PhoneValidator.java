
package ua.bmet;

public class PhoneValidator {

    // Перевірка українського мобільного номера
    public static boolean isUaMobile(String phone) {

        if (phone == null || phone.isBlank()) {
            throw new IllegalArgumentException(
                    "Номер телефону не може бути порожнім"
            );
        }

        return phone.matches("\\+380\\d{9}");
    }

    // Нормалізація номера телефону
    public static String normalize(String phone) {

        if (phone == null || phone.isBlank()) {
            throw new IllegalArgumentException(
                    "Номер телефону не може бути порожнім"
            );
        }

        // Якщо номер починається з 0
        if (phone.matches("0\\d{9}")) {
            return "+38" + phone;
        }

        // Якщо номер уже має міжнародний формат
        if (phone.matches("\\+380\\d{9}")) {
            return phone;
        }

        throw new IllegalArgumentException(
                "Неправильний формат номера телефону"
        );
    }
}
