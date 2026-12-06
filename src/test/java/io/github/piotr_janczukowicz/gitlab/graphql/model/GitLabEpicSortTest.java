package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabEpicSortTest extends AbstractClosedStringEnumTest<GitLabEpicSort> {

    GitLabEpicSortTest() {
        super(GitLabEpicSort.class, GitLabEpicSort::of, GitLabEpicSort::value, "unknown-value");
    }
}
