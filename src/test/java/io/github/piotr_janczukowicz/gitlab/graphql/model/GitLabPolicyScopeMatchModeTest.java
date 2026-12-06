package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabPolicyScopeMatchModeTest extends AbstractOpenStringEnumTest<GitLabPolicyScopeMatchMode> {

    GitLabPolicyScopeMatchModeTest() {
        super(
                GitLabPolicyScopeMatchMode.class,
                GitLabPolicyScopeMatchMode::of,
                GitLabPolicyScopeMatchMode::value,
                "unknown-value",
                GitLabPolicyScopeMatchMode.UNRECOGNIZED);
    }
}
