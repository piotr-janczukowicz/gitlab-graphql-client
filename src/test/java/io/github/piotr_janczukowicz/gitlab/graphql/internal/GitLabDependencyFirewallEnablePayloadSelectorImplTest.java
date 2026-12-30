package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyFirewallSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyFirewallStatus;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDependencyFirewallEnablePayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + ","
            + "\"dependencyFirewall\":{\"status\": \"OFF\"}" + "," + "\"errors\":[\"x\"]" + "}";

    private static List<Object> readWithArguments(final GitLabDependencyFirewallEnablePayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.dependencyFirewall(GitLabDependencyFirewallSelector::status));
        values.add(selector.errors());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDependencyFirewallEnablePayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDependencyFirewallEnablePayloadSelectorImpl::new,
                GitLabDependencyFirewallEnablePayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", GitLabDependencyFirewallStatus.OFF, List.of("x"));
    }
}
