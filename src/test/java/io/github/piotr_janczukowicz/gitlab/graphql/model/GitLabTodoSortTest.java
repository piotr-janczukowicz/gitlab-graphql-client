package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabTodoSortTest extends AbstractClosedStringEnumTest<GitLabTodoSort> {

    GitLabTodoSortTest() {
        super(GitLabTodoSort.class, GitLabTodoSort::of, GitLabTodoSort::value, "unknown-value");
    }
}
