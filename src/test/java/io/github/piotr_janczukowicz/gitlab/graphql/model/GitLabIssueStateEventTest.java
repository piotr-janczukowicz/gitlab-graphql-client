package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabIssueStateEventTest extends AbstractClosedStringEnumTest<GitLabIssueStateEvent> {

    GitLabIssueStateEventTest() {
        super(GitLabIssueStateEvent.class, GitLabIssueStateEvent::of, GitLabIssueStateEvent::value, "unknown-value");
    }
}
