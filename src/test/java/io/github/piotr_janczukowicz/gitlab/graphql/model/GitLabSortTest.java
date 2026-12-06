package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabSortTest extends AbstractClosedStringEnumTest<GitLabSort> {

    GitLabSortTest() {
        super(GitLabSort.class, GitLabSort::of, GitLabSort::value, "unknown-value");
    }
}
