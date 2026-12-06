package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabPolicyEnforcementTypeTest extends AbstractOpenStringEnumTest<GitLabPolicyEnforcementType> {

    GitLabPolicyEnforcementTypeTest() {
        super(
                GitLabPolicyEnforcementType.class,
                GitLabPolicyEnforcementType::of,
                GitLabPolicyEnforcementType::value,
                "unknown-value",
                GitLabPolicyEnforcementType.UNRECOGNIZED);
    }
}
