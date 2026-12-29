package featuremodules.diyforge30b;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Add project completion certificates
 *
 * Record project completion reviews and certificate references.
 *
 * Standalone feature module prepared for future application integration.
 */
public final class ProjectCompletionCertificate {

    private static final List<String> REQUIRED_FIELDS;

    static {
        List<String> fields = new ArrayList<>();
        Collections.addAll(fields, "projectId", "completedBy", "completionDate", "reviewStatus", "certificateReference");
        REQUIRED_FIELDS = Collections.unmodifiableList(fields);
    }

    private ProjectCompletionCertificate() {
        // Utility class.
    }

    public static Map<String, Object> createRecord(Map<String, Object> input) {
        Map<String, Object> record = new LinkedHashMap<>();

        if (input != null) {
            record.putAll(input);
        }

        record.putIfAbsent("id", UUID.randomUUID().toString());
        record.putIfAbsent("createdAt", Instant.now().toString());
        record.put("updatedAt", Instant.now().toString());

        List<String> errors = validateRecord(record);

        if (!errors.isEmpty()) {
            throw new IllegalArgumentException(String.join("; ", errors));
        }

        return record;
    }

    public static List<String> validateRecord(Map<String, Object> record) {
        List<String> errors = new ArrayList<>();

        if (record == null) {
            errors.add("A valid record is required.");
            return errors;
        }

        for (String field : REQUIRED_FIELDS) {
            Object value = record.get(field);

            if (value == null ||
                (value instanceof String && ((String) value).trim().isEmpty())) {
                errors.add(field + " is required.");
            }
        }

        return errors;
    }

    public static double calculatePercentage(double part, double total) {
        if (!Double.isFinite(part) ||
            !Double.isFinite(total) ||
            total <= 0) {
            return 0.0;
        }

        return Math.round((part / total) * 10000.0) / 100.0;
    }

    public static List<String> getRequiredFields() {
        return REQUIRED_FIELDS;
    }

    public static String getFeatureTitle() {
        return "Add project completion certificates";
    }

    public static String getFeatureDescription() {
        return "Record project completion reviews and certificate references.";
    }
}
