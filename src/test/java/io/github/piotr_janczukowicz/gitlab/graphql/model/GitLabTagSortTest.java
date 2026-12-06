package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabTagSortTest extends AbstractClosedStringEnumTest<GitLabTagSort> {

    GitLabTagSortTest() {
        super(GitLabTagSort.class, GitLabTagSort::of, GitLabTagSort::value, "unknown-value");
    }
}
