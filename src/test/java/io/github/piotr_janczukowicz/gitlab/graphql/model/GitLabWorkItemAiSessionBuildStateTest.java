package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabWorkItemAiSessionBuildStateTest extends AbstractOpenStringEnumTest<GitLabWorkItemAiSessionBuildState> {

    GitLabWorkItemAiSessionBuildStateTest() {
        super(
                GitLabWorkItemAiSessionBuildState.class,
                GitLabWorkItemAiSessionBuildState::of,
                GitLabWorkItemAiSessionBuildState::value,
                "unknown-value",
                GitLabWorkItemAiSessionBuildState.UNRECOGNIZED);
    }
}
