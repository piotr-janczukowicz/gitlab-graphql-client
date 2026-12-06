package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabIssuableStateTest extends AbstractClosedStringEnumTest<GitLabIssuableState> {

    GitLabIssuableStateTest() {
        super(GitLabIssuableState.class, GitLabIssuableState::of, GitLabIssuableState::value, "unknown-value");
    }
}
