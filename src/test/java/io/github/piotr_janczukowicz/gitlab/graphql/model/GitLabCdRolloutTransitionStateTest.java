package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabCdRolloutTransitionStateTest extends AbstractOpenStringEnumTest<GitLabCdRolloutTransitionState> {

    GitLabCdRolloutTransitionStateTest() {
        super(
                GitLabCdRolloutTransitionState.class,
                GitLabCdRolloutTransitionState::of,
                GitLabCdRolloutTransitionState::value,
                "unknown-value",
                GitLabCdRolloutTransitionState.UNRECOGNIZED);
    }
}
