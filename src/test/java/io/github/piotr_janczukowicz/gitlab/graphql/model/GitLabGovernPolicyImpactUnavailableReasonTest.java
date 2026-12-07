package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabGovernPolicyImpactUnavailableReasonTest
        extends AbstractOpenStringEnumTest<GitLabGovernPolicyImpactUnavailableReason> {

    GitLabGovernPolicyImpactUnavailableReasonTest() {
        super(
                GitLabGovernPolicyImpactUnavailableReason.class,
                GitLabGovernPolicyImpactUnavailableReason::of,
                GitLabGovernPolicyImpactUnavailableReason::value,
                "unknown-value",
                GitLabGovernPolicyImpactUnavailableReason.UNRECOGNIZED);
    }
}
