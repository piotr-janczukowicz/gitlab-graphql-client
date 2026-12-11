package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabArtifactCentralTrialStateTest extends AbstractOpenStringEnumTest<GitLabArtifactCentralTrialState> {

    GitLabArtifactCentralTrialStateTest() {
        super(
                GitLabArtifactCentralTrialState.class,
                GitLabArtifactCentralTrialState::of,
                GitLabArtifactCentralTrialState::value,
                "unknown-value",
                GitLabArtifactCentralTrialState.UNRECOGNIZED);
    }
}
