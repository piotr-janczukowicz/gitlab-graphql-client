package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabArtifactCentralTrialNotEligibleReasonTest
        extends AbstractOpenStringEnumTest<GitLabArtifactCentralTrialNotEligibleReason> {

    GitLabArtifactCentralTrialNotEligibleReasonTest() {
        super(
                GitLabArtifactCentralTrialNotEligibleReason.class,
                GitLabArtifactCentralTrialNotEligibleReason::of,
                GitLabArtifactCentralTrialNotEligibleReason::value,
                "unknown-value",
                GitLabArtifactCentralTrialNotEligibleReason.UNRECOGNIZED);
    }
}
