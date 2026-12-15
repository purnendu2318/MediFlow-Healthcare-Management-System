package com.mediflow.service;

import java.time.format.DateTimeParseException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertThrows;

/** Only synthetic invalid requests. Registration must stop before JDBC. */
class PatientServiceTest {
    private final PatientService service = new PatientService();

    private void register(String name, String phone, String dob) throws Exception {
        service.register(name, phone, null, dob, "Other", null);
    }

    @Test void rejectsMissingOrBlankNames() {
        for (String name : new String[]{null, "", "   "}) {
            assertThrows(IllegalArgumentException.class,
                () -> register(name, "5550100", "2001-01-01"));
        }
    }

    @Test void rejectsMissingShortLongAndAlphabeticPhones() {
        for (String phone : new String[]{null, "123456", "123456789012345678901", "555ABCD"}) {
            assertThrows(IllegalArgumentException.class,
                () -> register("Sample", phone, "2001-01-01"));
        }
    }

    @Test void rejectsImpossibleAndNonIsoDates() {
        for (String dob : new String[]{"2023-02-29", "2001-13-01", "01/01/2001"}) {
            assertThrows(DateTimeParseException.class,
                () -> register("Sample", "5550100", dob));
        }
    }
}
