package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabCdRolloutGateStateTest extends AbstractOpenStringEnumTest<GitLabCdRolloutGateState> {

    GitLabCdRolloutGateStateTest() {
        super(
                GitLabCdRolloutGateState.class,
                GitLabCdRolloutGateState::of,
                GitLabCdRolloutGateState::value,
                "unknown-value",
                GitLabCdRolloutGateState.UNRECOGNIZED);
    }
}
