package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabCdDeploymentTransitionStateTest extends AbstractOpenStringEnumTest<GitLabCdDeploymentTransitionState> {

    GitLabCdDeploymentTransitionStateTest() {
        super(
                GitLabCdDeploymentTransitionState.class,
                GitLabCdDeploymentTransitionState::of,
                GitLabCdDeploymentTransitionState::value,
                "unknown-value",
                GitLabCdDeploymentTransitionState.UNRECOGNIZED);
    }
}
