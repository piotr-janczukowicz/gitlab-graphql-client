package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabSearchLevelTest extends AbstractOpenStringEnumTest<GitLabSearchLevel> {

    GitLabSearchLevelTest() {
        super(
                GitLabSearchLevel.class,
                GitLabSearchLevel::of,
                GitLabSearchLevel::value,
                "unknown-value",
                GitLabSearchLevel.UNRECOGNIZED);
    }
}
