package api.tests;

import api.endpoints.UserEndpoints;
import api.models.User;
import api.utils.DataProviders;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

@Feature("User Management")  // Allure — grupišemo sve testove pod ovaj feature
public class UserTests extends BaseTest {

    // =========================================================
    // 1. CREATE
    // =========================================================

    @Test(dataProvider = "UserSets",
            dataProviderClass = DataProviders.class,
            description = "DDT: Kreiranje vise korisnika paralelno.")
    @Story("Kreiranje korisnika")
    @Description("Verifikuje da se korisnik uspesno kreira sa validnim podacima.")
    public void testCreateUser(User payload) {

        Response response = UserEndpoints.createUser(payload);

        Assert.assertEquals(response.getStatusCode(), 201,
                "Expected 201 Created, got: " + response.getStatusCode());
        Assert.assertEquals(response.jsonPath().getString("name"), payload.getName(),
                "Name mismatch!");
        Assert.assertEquals(response.jsonPath().getString("email"), payload.getEmail(),
                "Email mismatch!");
        Assert.assertNotNull(response.jsonPath().getString("id"),
                "ID should not be null after creation!");

        logger.info("✅ User created: " + payload.getName() + " | Thread: " + Thread.currentThread().getId());
    }

    // =========================================================
    // 2. READ
    // =========================================================

    @Test
    @Story("Citanje korisnika")
    @Description("Kreira korisnika, pa ga dohvata po ID-u i verifikuje podatke.")
    public void testGetUserById() {

        // Korak 1 — Kreiraj korisnika da dobijes ID
        User payload = new User(null, "Test User", "testuser_" + System.currentTimeMillis() + "@test.com", "male", "active");
        Response created = UserEndpoints.createUser(payload);
        Assert.assertEquals(created.getStatusCode(), 201);

        int userId = created.jsonPath().getInt("id");
        logger.info(">>> Created user with ID: " + userId);

        // Korak 2 — Dohvati tog korisnika
        Response fetched = UserEndpoints.getUserById(userId);

        Assert.assertEquals(fetched.getStatusCode(), 200,
                "Expected 200 OK");
        Assert.assertEquals(fetched.jsonPath().getInt("id"), userId,
                "ID mismatch!");
        Assert.assertEquals(fetched.jsonPath().getString("name"), payload.getName(),
                "Name mismatch!");

        logger.info("✅ User fetched: " + userId);
    }

    // =========================================================
    // 3. UPDATE
    // =========================================================

    @Test
    @Story("Azuriranje korisnika")
    @Description("Kreira korisnika, pa azurira njegovo ime i verifikuje promenu.")
    public void testUpdateUser() {

        // Korak 1 — Kreiraj korisnika
        User original = new User(null, "Original Name", "original_" + System.currentTimeMillis() + "@test.com", "male", "active");
        Response created = UserEndpoints.createUser(original);
        Assert.assertEquals(created.getStatusCode(), 201);

        int userId = created.jsonPath().getInt("id");

        // Korak 2 — Azuriraj korisnika
        User updated = new User(null, "Updated Name", original.getEmail(), "male", "active");
        Response response = UserEndpoints.updateUser(userId, updated);

        Assert.assertEquals(response.getStatusCode(), 200,
                "Expected 200 OK");
        Assert.assertEquals(response.jsonPath().getString("name"), "Updated Name",
                "Name should be updated!");

        logger.info("✅ User updated: " + userId);
    }

    // =========================================================
    // 4. DELETE
    // =========================================================

    @Test
    @Story("Brisanje korisnika")
    @Description("Kreira korisnika, brise ga, pa verifikuje da vise ne postoji.")
    public void testDeleteUser() {

        // Korak 1 — Kreiraj korisnika
        User payload = new User(null, "To Be Deleted", "delete_" + System.currentTimeMillis() + "@test.com", "female", "active");
        Response created = UserEndpoints.createUser(payload);
        Assert.assertEquals(created.getStatusCode(), 201);

        int userId = created.jsonPath().getInt("id");

        // Korak 2 — Obrisi korisnika
        Response deleted = UserEndpoints.deleteUser(userId);
        Assert.assertEquals(deleted.getStatusCode(), 204,
                "Expected 204 No Content");

        // Korak 3 — Verifikuj da ne postoji vise
        Response fetched = UserEndpoints.getUserById(userId);
        Assert.assertEquals(fetched.getStatusCode(), 404,
                "Expected 404 — user should not exist anymore!");

        logger.info("✅ User deleted: " + userId);
    }

    // =========================================================
    // 5. GET POSTS (NO_AUTH)
    // =========================================================

    @Test
    @Story("Javni endpointi")
    @Description("Verifikuje da javni endpoint radi bez autentifikacije.")
    public void testGetPosts() {

        Response response = UserEndpoints.getPosts();

        Assert.assertEquals(response.getStatusCode(), 200,
                "Expected 200 OK");
        Assert.assertTrue(response.jsonPath().getList("$").size() > 0,
                "Posts list should not be empty!");

        logger.info("✅ Posts fetched. Count: " + response.jsonPath().getList("$").size());
    }
}