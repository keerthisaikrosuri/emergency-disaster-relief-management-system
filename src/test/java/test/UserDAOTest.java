
package test;

import config.DBConnection;
import dao.UserDAO;
import model.User;

import java.sql.Connection;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;

import static org.junit.jupiter.api.Assertions.*;

@EnabledIfEnvironmentVariable(
        named = "RUN_DB_TESTS",
        matches = "true"
)
public class UserDAOTest {

    private final UserDAO dao = new UserDAO();

    @BeforeAll
    static void verifyDatabaseConnection() throws Exception {

        try (Connection con = DBConnection.getConnection()) {
            assertTrue(con.isValid(5));
        }

        assertNotNull(System.getenv("TEST_ADMIN_PASSWORD"),
                "TEST_ADMIN_PASSWORD must be configured");
    }

    @Test
    void existingUserShouldBeFound() {

        User user = dao.getUserByUsername("admin1");

        assertNotNull(user);
        assertEquals("admin1", user.getUsername());
    }

    @Test
    void validLoginShouldSucceed() {

        String password =
                System.getenv("TEST_ADMIN_PASSWORD");

        User user = dao.login("admin1", password);

        assertNotNull(user);
        assertEquals("admin1", user.getUsername());
    }

    @Test
    void incorrectPasswordShouldBeRejected() {

        String wrongPassword =
                System.getenv("TEST_ADMIN_PASSWORD") + "-wrong";

        User user = dao.login("admin1", wrongPassword);

        assertNull(user);
    }

    @Test
    void nonexistentUserShouldBeRejected() {

        User user = dao.login(
                "nonexistent_test_user",
                "InvalidPassword123!");

        assertNull(user);
    }

    @Test
    void sqlInjectionShouldBeRejected() {

        User user = dao.login(
                "' OR '1'='1' -- ",
                "InvalidPassword123!");

        assertNull(user);
    }

    @Test
    void adminRoleShouldBeReturnedCorrectly() {

        User user = dao.login(
                "admin1",
                System.getenv("TEST_ADMIN_PASSWORD"));

        assertNotNull(user);
        assertEquals("ADMIN", user.getRole());
    }

    @Test
    void activeUserStatusShouldBeReturnedCorrectly() {

        User user = dao.getUserByUsername("admin1");

        assertNotNull(user);
        assertEquals("Active", user.getStatus());
    }
}
