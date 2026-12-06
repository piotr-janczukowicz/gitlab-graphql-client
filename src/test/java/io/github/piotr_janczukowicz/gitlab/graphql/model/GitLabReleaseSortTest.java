package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabReleaseSortTest extends AbstractClosedStringEnumTest<GitLabReleaseSort> {

    GitLabReleaseSortTest() {
        super(GitLabReleaseSort.class, GitLabReleaseSort::of, GitLabReleaseSort::value, "unknown-value");
    }
}
