package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupReleaseSortTest extends AbstractClosedStringEnumTest<GitLabGroupReleaseSort> {

    GitLabGroupReleaseSortTest() {
        super(GitLabGroupReleaseSort.class, GitLabGroupReleaseSort::of, GitLabGroupReleaseSort::value, "unknown-value");
    }
}
