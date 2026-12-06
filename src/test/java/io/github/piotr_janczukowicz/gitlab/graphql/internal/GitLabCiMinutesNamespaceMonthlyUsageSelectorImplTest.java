package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiMinutesProjectMonthlyUsageSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabCiMinutesNamespaceMonthlyUsageSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"minutes\":1" + "," + "\"month\":\"x\"" + "," + "\"monthIso8601\":\"2024-05-01\"" + ","
                    + "\"projects\":{\"nodes\": [{\"minutes\": 1}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
                    + "," + "\"sharedRunnersDuration\":1" + "}";

    private static List<Object> readWithArguments(final GitLabCiMinutesNamespaceMonthlyUsageSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.minutes());
        values.add(selector.month());
        values.add(selector.monthIso8601());
        values.add(selector.projects(Paging.first(1), GitLabCiMinutesProjectMonthlyUsageSelector::minutes));
        values.add(selector.sharedRunnersDuration());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiMinutesNamespaceMonthlyUsageSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCiMinutesNamespaceMonthlyUsageSelectorImpl::new,
                GitLabCiMinutesNamespaceMonthlyUsageSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(1, "x", LocalDate.of(2024, 5, 1), new Connection<>(List.of(1), false, null), 1);
    }
}
