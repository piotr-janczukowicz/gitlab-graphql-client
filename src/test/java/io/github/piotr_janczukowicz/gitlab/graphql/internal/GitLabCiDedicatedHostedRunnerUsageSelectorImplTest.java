package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiDeletedNamespaceSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiDedicatedHostedRunnerUsageSelectorImplTest {

    private static final String RESPONSE = "{" + "\"billingMonth\":\"x\"" + ","
            + "\"billingMonthIso8601\":\"2024-05-01\"" + "," + "\"computeMinutes\":1" + ","
            + "\"computeMinutesUsage\":1.5" + "," + "\"durationMinutes\":1.5" + "," + "\"durationSeconds\":1" + ","
            + "\"rootNamespace\":{\"__typename\": \"CiDeletedNamespace\", \"id\": \"x\"}" + "}";

    private static List<Object> readWithArguments(final GitLabCiDedicatedHostedRunnerUsageSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.billingMonth());
        values.add(selector.billingMonthIso8601());
        values.add(selector.computeMinutes());
        values.add(selector.computeMinutesUsage());
        values.add(selector.durationMinutes());
        values.add(selector.durationSeconds());
        values.add(selector.rootNamespace(
                child -> child.on(GitLabCiDeletedNamespaceSelector.class, GitLabCiDeletedNamespaceSelector::id)));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiDedicatedHostedRunnerUsageSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCiDedicatedHostedRunnerUsageSelectorImpl::new,
                GitLabCiDedicatedHostedRunnerUsageSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", LocalDate.of(2024, 5, 1), 1, 1.5, 1.5, 1, "x");
    }
}
