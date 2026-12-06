package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabIssueStateTest extends AbstractOpenStringEnumTest<GitLabIssueState> {

    GitLabIssueStateTest() {
        super(
                GitLabIssueState.class,
                GitLabIssueState::of,
                GitLabIssueState::value,
                "unknown-value",
                GitLabIssueState.UNRECOGNIZED);
    }
}
