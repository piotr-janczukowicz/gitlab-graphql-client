package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabCdDeploymentStateTest extends AbstractOpenStringEnumTest<GitLabCdDeploymentState> {

    GitLabCdDeploymentStateTest() {
        super(
                GitLabCdDeploymentState.class,
                GitLabCdDeploymentState::of,
                GitLabCdDeploymentState::value,
                "unknown-value",
                GitLabCdDeploymentState.UNRECOGNIZED);
    }
}
