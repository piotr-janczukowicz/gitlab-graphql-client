package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabCdRolloutStateTest extends AbstractOpenStringEnumTest<GitLabCdRolloutState> {

    GitLabCdRolloutStateTest() {
        super(
                GitLabCdRolloutState.class,
                GitLabCdRolloutState::of,
                GitLabCdRolloutState::value,
                "unknown-value",
                GitLabCdRolloutState.UNRECOGNIZED);
    }
}
