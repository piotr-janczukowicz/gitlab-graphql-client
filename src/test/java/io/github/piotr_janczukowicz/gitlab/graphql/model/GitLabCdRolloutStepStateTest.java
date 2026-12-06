package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabCdRolloutStepStateTest extends AbstractOpenStringEnumTest<GitLabCdRolloutStepState> {

    GitLabCdRolloutStepStateTest() {
        super(
                GitLabCdRolloutStepState.class,
                GitLabCdRolloutStepState::of,
                GitLabCdRolloutStepState::value,
                "unknown-value",
                GitLabCdRolloutStepState.UNRECOGNIZED);
    }
}
