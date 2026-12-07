package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabArtifactRegistryTrialStateTest extends AbstractOpenStringEnumTest<GitLabArtifactRegistryTrialState> {

    GitLabArtifactRegistryTrialStateTest() {
        super(
                GitLabArtifactRegistryTrialState.class,
                GitLabArtifactRegistryTrialState::of,
                GitLabArtifactRegistryTrialState::value,
                "unknown-value",
                GitLabArtifactRegistryTrialState.UNRECOGNIZED);
    }
}
