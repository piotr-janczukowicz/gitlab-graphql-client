package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabCdRolloutEnvironmentStateTest extends AbstractOpenStringEnumTest<GitLabCdRolloutEnvironmentState> {

    GitLabCdRolloutEnvironmentStateTest() {
        super(
                GitLabCdRolloutEnvironmentState.class,
                GitLabCdRolloutEnvironmentState::of,
                GitLabCdRolloutEnvironmentState::value,
                "unknown-value",
                GitLabCdRolloutEnvironmentState.UNRECOGNIZED);
    }
}
