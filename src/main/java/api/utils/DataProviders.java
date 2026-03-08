package api.utils;

import api.models.User;
import com.github.javafaker.Faker;
import org.testng.annotations.DataProvider;

public class DataProviders {

    @DataProvider(name = "UserSets", parallel = true) // 'parallel = true' je ključno!
    public Object[][] userDataProvider() {
        Faker faker = new Faker();

        // Kreiramo 3 različita korisnika koristeći naš POJO model
        User user1 = new User(null, faker.name().fullName(), faker.internet().safeEmailAddress(), "male", "active");
        User user2 = new User(null, faker.name().fullName(), faker.internet().safeEmailAddress(), "female", "active");
        User user3 = new User(null, faker.name().fullName(), faker.internet().safeEmailAddress(), "male", "inactive");

        return new Object[][] {
                { user1 },
                { user2 },
                { user3 }
        };
    }
}