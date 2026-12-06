package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabUserStateTest extends AbstractOpenStringEnumTest<GitLabUserState> {

    GitLabUserStateTest() {
        super(
                GitLabUserState.class,
                GitLabUserState::of,
                GitLabUserState::value,
                "unknown-value",
                GitLabUserState.UNRECOGNIZED);
    }
}
