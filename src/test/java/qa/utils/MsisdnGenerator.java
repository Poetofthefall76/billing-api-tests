package qa.utils;

import net.datafaker.Faker;
import qa.config.Config;

public class MsisdnGenerator {

    private static final Faker faker = new Faker();

    public static String generateUniqueMsisdn() {
        String randomPart = faker.number().digits(7);
        return Config.PHONE_PREFIX + randomPart;
    }
}
