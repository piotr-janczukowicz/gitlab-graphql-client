package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabDependencyFirewallRuleTypeTest extends AbstractOpenStringEnumTest<GitLabDependencyFirewallRuleType> {

    GitLabDependencyFirewallRuleTypeTest() {
        super(
                GitLabDependencyFirewallRuleType.class,
                GitLabDependencyFirewallRuleType::of,
                GitLabDependencyFirewallRuleType::value,
                "unknown-value",
                GitLabDependencyFirewallRuleType.UNRECOGNIZED);
    }
}
