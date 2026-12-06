package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabMergeRequestSortTest extends AbstractClosedStringEnumTest<GitLabMergeRequestSort> {

    GitLabMergeRequestSortTest() {
        super(GitLabMergeRequestSort.class, GitLabMergeRequestSort::of, GitLabMergeRequestSort::value, "unknown-value");
    }
}
