
package test;

import org.junit.jupiter.api.Test;
import security.AccessControl;

import static org.junit.jupiter.api.Assertions.*;

class AccessControlTest {

    @Test
    void adminShouldAccessAllModules() {

        String[] modules = {
            "DISASTERS", "VICTIMS", "VOLUNTEERS",
            "SHELTERS", "RESOURCES", "DONATIONS",
            "RELIEF REQUESTS", "DISTRIBUTION", "REPORTS"
        };

        for (String module : modules) {
            assertTrue(AccessControl.hasAccess("ADMIN", module));
        }
    }

    @Test
    void coordinatorShouldAccessAllowedModules() {

        String[] modules = {
            "DISASTERS", "VICTIMS", "VOLUNTEERS",
            "SHELTERS", "RESOURCES", "RELIEF REQUESTS",
            "DISTRIBUTION", "REPORTS"
        };

        for (String module : modules) {
            assertTrue(AccessControl.hasAccess(
                    "RELIEF_COORDINATOR", module));
        }
    }

    @Test
    void coordinatorShouldNotAccessDonations() {

        assertFalse(AccessControl.hasAccess(
                "RELIEF_COORDINATOR", "DONATIONS"));
    }

    @Test
    void shelterStaffShouldAccessAllowedModules() {

        String[] modules = {
            "VICTIMS", "SHELTERS",
            "RESOURCES", "RELIEF REQUESTS"
        };

        for (String module : modules) {
            assertTrue(AccessControl.hasAccess(
                    "SHELTER_STAFF", module));
        }
    }

    @Test
    void shelterStaffShouldNotAccessRestrictedModules() {

        String[] modules = {
            "DISASTERS", "VOLUNTEERS", "DONATIONS",
            "DISTRIBUTION", "REPORTS"
        };

        for (String module : modules) {
            assertFalse(AccessControl.hasAccess(
                    "SHELTER_STAFF", module));
        }
    }

    @Test
    void unknownRoleShouldBeRejected() {

        assertFalse(AccessControl.hasAccess(
                "UNKNOWN", "DISASTERS"));
    }

    @Test
    void unknownModuleShouldBeRejected() {

        assertFalse(AccessControl.hasAccess(
                "ADMIN", "UNKNOWN_MODULE"));
    }

    @Test
    void nullRoleShouldBeRejected() {

        assertFalse(AccessControl.hasAccess(
                null, "DISASTERS"));
    }

    @Test
    void nullModuleShouldBeRejected() {

        assertFalse(AccessControl.hasAccess(
                "ADMIN", null));
    }
}
