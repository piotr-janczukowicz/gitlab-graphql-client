package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabDependencyFirewallEnforcementStateTest
        extends AbstractOpenStringEnumTest<GitLabDependencyFirewallEnforcementState> {

    GitLabDependencyFirewallEnforcementStateTest() {
        super(
                GitLabDependencyFirewallEnforcementState.class,
                GitLabDependencyFirewallEnforcementState::of,
                GitLabDependencyFirewallEnforcementState::value,
                "unknown-value",
                GitLabDependencyFirewallEnforcementState.UNRECOGNIZED);
    }
}
