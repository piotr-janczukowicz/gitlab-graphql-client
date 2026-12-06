package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabAiSelfHostedModelReleaseStateTest extends AbstractOpenStringEnumTest<GitLabAiSelfHostedModelReleaseState> {

    GitLabAiSelfHostedModelReleaseStateTest() {
        super(
                GitLabAiSelfHostedModelReleaseState.class,
                GitLabAiSelfHostedModelReleaseState::of,
                GitLabAiSelfHostedModelReleaseState::value,
                "unknown-value",
                GitLabAiSelfHostedModelReleaseState.UNRECOGNIZED);
    }
}
