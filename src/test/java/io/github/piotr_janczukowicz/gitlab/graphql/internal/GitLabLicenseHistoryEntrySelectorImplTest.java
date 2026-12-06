package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabLicenseHistoryEntrySelectorImplTest {

    private static final String RESPONSE = "{" + "\"activatedAt\":\"2024-05-01\"" + ","
            + "\"blockChangesAt\":\"2024-05-01\"" + "," + "\"company\":\"x\"" + "," + "\"createdAt\":\"2024-05-01\""
            + "," + "\"email\":\"x\"" + "," + "\"expiresAt\":\"2024-05-01\"" + "," + "\"id\":\"x\"" + ","
            + "\"name\":\"x\"" + "," + "\"plan\":\"x\"" + "," + "\"startsAt\":\"2024-05-01\"" + "," + "\"type\":\"x\""
            + "," + "\"usersInLicenseCount\":1" + "}";

    private static List<Object> readWithArguments(final GitLabLicenseHistoryEntrySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.activatedAt());
        values.add(selector.blockChangesAt());
        values.add(selector.company());
        values.add(selector.createdAt());
        values.add(selector.email());
        values.add(selector.expiresAt());
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.plan());
        values.add(selector.startsAt());
        values.add(selector.type());
        values.add(selector.usersInLicenseCount());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabLicenseHistoryEntrySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabLicenseHistoryEntrySelectorImpl::new,
                GitLabLicenseHistoryEntrySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        LocalDate.of(2024, 5, 1),
                        LocalDate.of(2024, 5, 1),
                        "x",
                        LocalDate.of(2024, 5, 1),
                        "x",
                        LocalDate.of(2024, 5, 1),
                        "x",
                        "x",
                        "x",
                        LocalDate.of(2024, 5, 1),
                        "x",
                        1);
    }
}
