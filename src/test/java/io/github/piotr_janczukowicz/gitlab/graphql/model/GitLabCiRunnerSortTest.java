package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabCiRunnerSortTest extends AbstractClosedStringEnumTest<GitLabCiRunnerSort> {

    GitLabCiRunnerSortTest() {
        super(GitLabCiRunnerSort.class, GitLabCiRunnerSort::of, GitLabCiRunnerSort::value, "unknown-value");
    }
}
