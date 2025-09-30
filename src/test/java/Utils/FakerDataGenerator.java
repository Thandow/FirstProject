package Utils;

import com.github.javafaker.Faker;

public class FakerDataGenerator {
    static Faker faker = new Faker();

    public static String firstname = faker.name().firstName();
    public static String address = faker.address().cityName();
    public static String surname = faker.name().lastName();


}
