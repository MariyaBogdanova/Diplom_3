package support;

import java.util.UUID;

public class UserGenerator {

    public static User randomUser() {
        String unique = UUID.randomUUID().toString().substring(0, 8);
        return new User(
                "test-" + unique + "@yandex.ru",
                "password" + unique,
                "test-" + unique
        );
    }

}
