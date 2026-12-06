package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabIterationSortTest extends AbstractClosedStringEnumTest<GitLabIterationSort> {

    GitLabIterationSortTest() {
        super(GitLabIterationSort.class, GitLabIterationSort::of, GitLabIterationSort::value, "unknown-value");
    }
}
