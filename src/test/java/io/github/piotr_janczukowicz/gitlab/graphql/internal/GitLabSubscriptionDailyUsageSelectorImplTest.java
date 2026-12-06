package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSubscriptionDailyUsageSelectorImplTest {

    private static final String RESPONSE = "{" + "\"creditsUsed\":1.5" + "," + "\"date\":\"2024-05-01\"" + "}";

    private static List<Object> readWithArguments(final GitLabSubscriptionDailyUsageSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.creditsUsed());
        values.add(selector.date());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSubscriptionDailyUsageSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSubscriptionDailyUsageSelectorImpl::new,
                GitLabSubscriptionDailyUsageSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1.5, LocalDate.of(2024, 5, 1));
    }
}
