import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * Add protective equipment checklists
 *
 * Track required protective equipment and readiness before project work.
 *
 * Standalone DIYForge extension foundation.
 * This class has no external framework dependencies.
 */
public final class ProtectiveEquipmentChecklist {

    public static final String FEATURE_KEY = "protective-equipment-checklist";

    public static final String DESCRIPTION =
            "Track required protective equipment and readiness before project work.";

    private static final List<String> REQUIRED_FIELDS =
            Collections.unmodifiableList(Arrays.asList("equipmentName", "projectId"));

    private ProtectiveEquipmentChecklist() {
        // Utility class.
    }

    /**
     * Returns the fields required by this feature.
     */
    public static List<String> getRequiredFields() {
        return REQUIRED_FIELDS;
    }

    /**
     * Validates that all required fields are present and non-empty.
     *
     * @param data feature data
     * @return validation errors; an empty list means valid
     */
    public static List<String> validate(Map<String, String> data) {
        List<String> errors = new ArrayList<String>();

        if (data == null) {
            errors.add("Input data is required.");
            return errors;
        }

        for (String field : REQUIRED_FIELDS) {
            String value = data.get(field);

            if (value == null || value.trim().isEmpty()) {
                errors.add("Missing required field: " + field);
            }
        }

        return errors;
    }

    /**
     * Checks whether the supplied data satisfies this feature's requirements.
     *
     * @param data feature data
     * @return true when all required fields are present
     */
    public static boolean isReady(Map<String, String> data) {
        return validate(data).isEmpty();
    }

    /**
     * Normalizes user-provided text.
     *
     * @param value input text
     * @return trimmed text, or an empty string for null
     */
    public static String normalizeText(String value) {
        return value == null ? "" : value.trim();
    }

    /**
     * Calculates the percentage of completed items.
     *
     * @param completed completed item count
     * @param total total item count
     * @return completion percentage between 0 and 100
     */
    public static double completionPercentage(int completed, int total) {
        if (total <= 0) {
            return 0.0;
        }

        int safeCompleted = Math.max(0, Math.min(completed, total));

        return (safeCompleted * 100.0) / total;
    }
}
