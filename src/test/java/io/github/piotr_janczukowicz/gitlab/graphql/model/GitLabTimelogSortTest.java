package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabTimelogSortTest extends AbstractClosedStringEnumTest<GitLabTimelogSort> {

    GitLabTimelogSortTest() {
        super(GitLabTimelogSort.class, GitLabTimelogSort::of, GitLabTimelogSort::value, "unknown-value");
    }
}
