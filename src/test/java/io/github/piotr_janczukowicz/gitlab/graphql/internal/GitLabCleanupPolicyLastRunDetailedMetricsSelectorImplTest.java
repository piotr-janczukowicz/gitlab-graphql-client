package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCleanupPolicyLastRunUpstreamMetricsSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCleanupPolicyLastRunDetailedMetricsSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"container\":{\"deletedEntriesCount\": 1}" + "," + "\"maven\":{\"deletedEntriesCount\": 1}" + "}";

    private static List<Object> readWithArguments(
            final GitLabCleanupPolicyLastRunDetailedMetricsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.container(GitLabCleanupPolicyLastRunUpstreamMetricsSelector::deletedEntriesCount));
        values.add(selector.maven(GitLabCleanupPolicyLastRunUpstreamMetricsSelector::deletedEntriesCount));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCleanupPolicyLastRunDetailedMetricsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCleanupPolicyLastRunDetailedMetricsSelectorImpl::new,
                GitLabCleanupPolicyLastRunDetailedMetricsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, 1);
    }
}
