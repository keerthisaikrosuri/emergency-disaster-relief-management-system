
package security;

import java.util.Set;

public final class AccessControl {

    private AccessControl() {
    }

    private static final Set<String> ADMIN_MODULES = Set.of(
            "DISASTERS", "VICTIMS", "VOLUNTEERS",
            "SHELTERS", "RESOURCES", "DONATIONS",
            "RELIEF REQUESTS", "DISTRIBUTION", "REPORTS"
    );

    private static final Set<String> COORDINATOR_MODULES = Set.of(
            "DISASTERS", "VICTIMS", "VOLUNTEERS",
            "SHELTERS", "RESOURCES", "RELIEF REQUESTS",
            "DISTRIBUTION", "REPORTS"
    );

    private static final Set<String> SHELTER_MODULES = Set.of(
            "VICTIMS", "SHELTERS",
            "RESOURCES", "RELIEF REQUESTS"
    );

    public static boolean hasAccess(String role, String module) {

        if (role == null || module == null) {
            return false;
        }

        return switch (role) {

            case "ADMIN" ->
                    ADMIN_MODULES.contains(module);

            case "RELIEF_COORDINATOR" ->
                    COORDINATOR_MODULES.contains(module);

            case "SHELTER_STAFF" ->
                    SHELTER_MODULES.contains(module);

            default -> false;
        };
    }
}
