package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabCiRunnerCreationStateTest extends AbstractOpenStringEnumTest<GitLabCiRunnerCreationState> {

    GitLabCiRunnerCreationStateTest() {
        super(
                GitLabCiRunnerCreationState.class,
                GitLabCiRunnerCreationState::of,
                GitLabCiRunnerCreationState::value,
                "unknown-value",
                GitLabCiRunnerCreationState.UNRECOGNIZED);
    }
}
