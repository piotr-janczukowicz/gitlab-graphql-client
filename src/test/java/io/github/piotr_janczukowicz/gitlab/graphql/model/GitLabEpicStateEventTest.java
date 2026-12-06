package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabEpicStateEventTest extends AbstractClosedStringEnumTest<GitLabEpicStateEvent> {

    GitLabEpicStateEventTest() {
        super(GitLabEpicStateEvent.class, GitLabEpicStateEvent::of, GitLabEpicStateEvent::value, "unknown-value");
    }
}
