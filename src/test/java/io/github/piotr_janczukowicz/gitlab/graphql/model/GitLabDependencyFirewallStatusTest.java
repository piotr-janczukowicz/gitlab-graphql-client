package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabDependencyFirewallStatusTest extends AbstractOpenStringEnumTest<GitLabDependencyFirewallStatus> {

    GitLabDependencyFirewallStatusTest() {
        super(
                GitLabDependencyFirewallStatus.class,
                GitLabDependencyFirewallStatus::of,
                GitLabDependencyFirewallStatus::value,
                "unknown-value",
                GitLabDependencyFirewallStatus.UNRECOGNIZED);
    }
}
