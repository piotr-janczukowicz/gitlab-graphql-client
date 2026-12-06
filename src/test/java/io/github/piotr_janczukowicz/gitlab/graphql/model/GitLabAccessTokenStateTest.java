package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabAccessTokenStateTest extends AbstractClosedStringEnumTest<GitLabAccessTokenState> {

    GitLabAccessTokenStateTest() {
        super(GitLabAccessTokenState.class, GitLabAccessTokenState::of, GitLabAccessTokenState::value, "unknown-value");
    }
}
