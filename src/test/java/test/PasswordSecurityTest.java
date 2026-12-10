
package test;

import org.junit.jupiter.api.Test;
import org.mindrot.jbcrypt.BCrypt;

import static org.junit.jupiter.api.Assertions.*;

class PasswordSecurityTest {

    @Test
    void correctPasswordShouldBeAccepted() {

        String password = "TestPassword123!";
        String hash = BCrypt.hashpw(password, BCrypt.gensalt(12));

        assertTrue(BCrypt.checkpw(password, hash));
    }

    @Test
    void incorrectPasswordShouldBeRejected() {

        String hash = BCrypt.hashpw(
                "TestPassword123!", BCrypt.gensalt(12));

        assertFalse(BCrypt.checkpw("WrongPassword", hash));
    }

    @Test
    void passwordShouldNotBeStoredAsPlainText() {

        String password = "TestPassword123!";
        String hash = BCrypt.hashpw(password, BCrypt.gensalt(12));

        assertNotEquals(password, hash);
        assertEquals(60, hash.length());
    }

    @Test
    void samePasswordShouldGenerateDifferentHashes() {

        String password = "TestPassword123!";

        String hash1 = BCrypt.hashpw(password, BCrypt.gensalt(12));
        String hash2 = BCrypt.hashpw(password, BCrypt.gensalt(12));

        assertNotEquals(hash1, hash2);
    }
}
