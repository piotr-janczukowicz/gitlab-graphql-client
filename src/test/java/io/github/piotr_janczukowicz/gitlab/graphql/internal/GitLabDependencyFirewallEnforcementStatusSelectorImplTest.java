package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyFirewallEnforcementState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyFirewallMonitoringReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDependencyFirewallEnforcementStatusSelectorImplTest {

    private static final String RESPONSE = "{" + "\"changedBy\":{\"active\": true}" + "," + "\"reason\":\"TOGGLE_OFF\""
            + "," + "\"since\":\"2024-05-01T10:15:30Z\"" + "," + "\"state\":\"ENFORCING\"" + "}";

    private static List<Object> readWithArguments(
            final GitLabDependencyFirewallEnforcementStatusSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.changedBy(GitLabUserCoreSelector::active));
        values.add(selector.reason());
        values.add(selector.since());
        values.add(selector.state());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDependencyFirewallEnforcementStatusSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDependencyFirewallEnforcementStatusSelectorImpl::new,
                GitLabDependencyFirewallEnforcementStatusSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        GitLabDependencyFirewallMonitoringReason.TOGGLE_OFF,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        GitLabDependencyFirewallEnforcementState.ENFORCING);
    }
}
