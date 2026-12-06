package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectArchivedTest extends AbstractClosedStringEnumTest<GitLabProjectArchived> {

    GitLabProjectArchivedTest() {
        super(GitLabProjectArchived.class, GitLabProjectArchived::of, GitLabProjectArchived::value, "unknown-value");
    }
}
