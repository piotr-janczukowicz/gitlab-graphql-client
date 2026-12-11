package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabDependencyFirewallMonitoringReasonTest
        extends AbstractOpenStringEnumTest<GitLabDependencyFirewallMonitoringReason> {

    GitLabDependencyFirewallMonitoringReasonTest() {
        super(
                GitLabDependencyFirewallMonitoringReason.class,
                GitLabDependencyFirewallMonitoringReason::of,
                GitLabDependencyFirewallMonitoringReason::value,
                "unknown-value",
                GitLabDependencyFirewallMonitoringReason.UNRECOGNIZED);
    }
}
