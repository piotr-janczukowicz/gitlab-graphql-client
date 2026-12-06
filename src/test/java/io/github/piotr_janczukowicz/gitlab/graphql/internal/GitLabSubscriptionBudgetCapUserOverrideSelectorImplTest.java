package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSubscriptionBudgetCapUserOverrideSelectorImplTest {

    private static final String RESPONSE = "{" + "\"cap\":1.5" + "," + "\"capEnabled\":true" + ","
            + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"dailyCap\":1.5" + "," + "\"dailyCapEnabled\":true"
            + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"user\":{\"active\": true}" + "}";

    private static List<Object> readWithArguments(final GitLabSubscriptionBudgetCapUserOverrideSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.cap());
        values.add(selector.capEnabled());
        values.add(selector.createdAt());
        values.add(selector.dailyCap());
        values.add(selector.dailyCapEnabled());
        values.add(selector.updatedAt());
        values.add(selector.user(GitLabUserCoreSelector::active));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSubscriptionBudgetCapUserOverrideSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSubscriptionBudgetCapUserOverrideSelectorImpl::new,
                GitLabSubscriptionBudgetCapUserOverrideSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        1.5,
                        true,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        1.5,
                        true,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        true);
    }
}
