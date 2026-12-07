package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabArtifactRegistryTrialNotEligibleReasonTest
        extends AbstractOpenStringEnumTest<GitLabArtifactRegistryTrialNotEligibleReason> {

    GitLabArtifactRegistryTrialNotEligibleReasonTest() {
        super(
                GitLabArtifactRegistryTrialNotEligibleReason.class,
                GitLabArtifactRegistryTrialNotEligibleReason::of,
                GitLabArtifactRegistryTrialNotEligibleReason::value,
                "unknown-value",
                GitLabArtifactRegistryTrialNotEligibleReason.UNRECOGNIZED);
    }
}
