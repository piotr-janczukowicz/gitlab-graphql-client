package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabMergeRequestNewStateTest extends AbstractClosedStringEnumTest<GitLabMergeRequestNewState> {

    GitLabMergeRequestNewStateTest() {
        super(
                GitLabMergeRequestNewState.class,
                GitLabMergeRequestNewState::of,
                GitLabMergeRequestNewState::value,
                "unknown-value");
    }
}
