package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCurrentLicenseSelectorImplTest {

    private static final String RESPONSE = "{" + "\"activatedAt\":\"2024-05-01\"" + "," + "\"billableUsersCount\":1"
            + "," + "\"blockChangesAt\":\"2024-05-01\"" + "," + "\"company\":\"x\"" + ","
            + "\"createdAt\":\"2024-05-01\"" + "," + "\"email\":\"x\"" + "," + "\"expiresAt\":\"2024-05-01\"" + ","
            + "\"hasGitlabCreditsAddOn\":true" + "," + "\"id\":\"x\"" + "," + "\"lastSync\":\"2024-05-01T10:15:30Z\""
            + "," + "\"maximumUserCount\":1" + "," + "\"name\":\"x\"" + "," + "\"plan\":\"x\"" + ","
            + "\"startsAt\":\"2024-05-01\"" + "," + "\"subscriptionName\":\"x\"" + "," + "\"trial\":true" + ","
            + "\"type\":\"x\"" + "," + "\"usersInLicenseCount\":1" + "," + "\"usersOverLicenseCount\":1" + "}";

    private static List<Object> readWithArguments(final GitLabCurrentLicenseSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.activatedAt());
        values.add(selector.billableUsersCount());
        values.add(selector.blockChangesAt());
        values.add(selector.company());
        values.add(selector.createdAt());
        values.add(selector.email());
        values.add(selector.expiresAt());
        values.add(selector.hasGitlabCreditsAddOn());
        values.add(selector.id());
        values.add(selector.lastSync());
        values.add(selector.maximumUserCount());
        values.add(selector.name());
        values.add(selector.plan());
        values.add(selector.startsAt());
        values.add(selector.subscriptionName());
        values.add(selector.trial());
        values.add(selector.type());
        values.add(selector.usersInLicenseCount());
        values.add(selector.usersOverLicenseCount());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCurrentLicenseSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCurrentLicenseSelectorImpl::new,
                GitLabCurrentLicenseSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        LocalDate.of(2024, 5, 1),
                        1,
                        LocalDate.of(2024, 5, 1),
                        "x",
                        LocalDate.of(2024, 5, 1),
                        "x",
                        LocalDate.of(2024, 5, 1),
                        true,
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        1,
                        "x",
                        "x",
                        LocalDate.of(2024, 5, 1),
                        "x",
                        true,
                        "x",
                        1,
                        1);
    }
}
