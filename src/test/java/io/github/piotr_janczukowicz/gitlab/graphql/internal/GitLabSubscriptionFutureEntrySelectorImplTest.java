package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSubscriptionFutureEntrySelectorImplTest {

    private static final String RESPONSE = "{" + "\"company\":\"x\"" + "," + "\"email\":\"x\"" + ","
            + "\"expiresAt\":\"2024-05-01\"" + "," + "\"name\":\"x\"" + "," + "\"plan\":\"x\"" + ","
            + "\"startsAt\":\"2024-05-01\"" + "," + "\"type\":\"x\"" + "," + "\"usersInLicenseCount\":1" + "}";

    private static List<Object> readWithArguments(final GitLabSubscriptionFutureEntrySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.company());
        values.add(selector.email());
        values.add(selector.expiresAt());
        values.add(selector.name());
        values.add(selector.plan());
        values.add(selector.startsAt());
        values.add(selector.type());
        values.add(selector.usersInLicenseCount());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSubscriptionFutureEntrySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSubscriptionFutureEntrySelectorImpl::new,
                GitLabSubscriptionFutureEntrySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly("x", "x", LocalDate.of(2024, 5, 1), "x", "x", LocalDate.of(2024, 5, 1), "x", 1);
    }
}
