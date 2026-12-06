package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitySeverity;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDependencyFirewallSeverityCountSelectorImplTest {

    private static final String RESPONSE = "{" + "\"count\":1" + "," + "\"severity\":\"INFO\"" + "}";

    private static List<Object> readWithArguments(final GitLabDependencyFirewallSeverityCountSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.count());
        values.add(selector.severity());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDependencyFirewallSeverityCountSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDependencyFirewallSeverityCountSelectorImpl::new,
                GitLabDependencyFirewallSeverityCountSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, GitLabVulnerabilitySeverity.INFO);
    }
}
