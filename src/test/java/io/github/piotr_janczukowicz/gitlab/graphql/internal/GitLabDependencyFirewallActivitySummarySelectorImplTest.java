package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyFirewallEnforcementStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyFirewallMonitoringReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyFirewallSeverityCountSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDependencyFirewallActivitySummarySelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"activeRules\":1" + "," + "\"allowed\":1" + "," + "\"blocked\":1" + "," + "\"blockingRules\":1"
                    + "," + "\"enforcementStatus\":{\"reason\": \"TOGGLE_OFF\"}" + "," + "\"licenseRisksPrevented\":1"
                    + "," + "\"licenseRisksWarnedOnly\":1" + "," + "\"maliciousPackagesPrevented\":1" + ","
                    + "\"maliciousPackagesWarnedOnly\":1" + "," + "\"totalTriggers\":1" + ","
                    + "\"vulnerabilitiesPrevented\":1" + "," + "\"vulnerabilitiesPreventedBySeverity\":[{\"count\": 1}]"
                    + "," + "\"warned\":1" + "," + "\"warningRules\":1" + "}";

    private static List<Object> readWithArguments(final GitLabDependencyFirewallActivitySummarySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.activeRules());
        values.add(selector.allowed());
        values.add(selector.blocked());
        values.add(selector.blockingRules());
        values.add(selector.enforcementStatus(GitLabDependencyFirewallEnforcementStatusSelector::reason));
        values.add(selector.licenseRisksPrevented());
        values.add(selector.licenseRisksWarnedOnly());
        values.add(selector.maliciousPackagesPrevented());
        values.add(selector.maliciousPackagesWarnedOnly());
        values.add(selector.totalTriggers());
        values.add(selector.vulnerabilitiesPrevented());
        values.add(selector.vulnerabilitiesPreventedBySeverity(GitLabDependencyFirewallSeverityCountSelector::count));
        values.add(selector.warned());
        values.add(selector.warningRules());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDependencyFirewallActivitySummarySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDependencyFirewallActivitySummarySelectorImpl::new,
                GitLabDependencyFirewallActivitySummarySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        1,
                        1,
                        1,
                        1,
                        GitLabDependencyFirewallMonitoringReason.TOGGLE_OFF,
                        1,
                        1,
                        1,
                        1,
                        1,
                        1,
                        List.of(1),
                        1,
                        1);
    }
}
