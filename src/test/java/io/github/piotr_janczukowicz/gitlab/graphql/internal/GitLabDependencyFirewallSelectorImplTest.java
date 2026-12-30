package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyFirewallStatus;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDependencyFirewallSelectorImplTest {

    private static final String RESPONSE = "{" + "\"status\":\"OFF\"" + "}";

    private static List<Object> readWithArguments(final GitLabDependencyFirewallSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.status());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDependencyFirewallSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDependencyFirewallSelectorImpl::new,
                GitLabDependencyFirewallSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(GitLabDependencyFirewallStatus.OFF);
    }
}
