package Utils;

import com.github.javafaker.Faker;

public class FakeDataGenerator {

    static Faker faker = new Faker();

    public static String firstName =faker.name().firstName();
    public static String address =faker.address().cityName();
    public static String surname =faker.name().lastName();

    public static String generateRandomEmail() {
        return "user_" + System.currentTimeMillis() + "_" + java.util.UUID.randomUUID().toString().substring(0, 5) + "@example.com";
    }

}
