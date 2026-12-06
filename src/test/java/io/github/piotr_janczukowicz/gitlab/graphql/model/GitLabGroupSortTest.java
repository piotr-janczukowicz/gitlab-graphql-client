package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupSortTest extends AbstractClosedStringEnumTest<GitLabGroupSort> {

    GitLabGroupSortTest() {
        super(GitLabGroupSort.class, GitLabGroupSort::of, GitLabGroupSort::value, "unknown-value");
    }
}
