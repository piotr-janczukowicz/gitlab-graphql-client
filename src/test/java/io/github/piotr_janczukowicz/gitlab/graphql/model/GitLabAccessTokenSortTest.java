package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabAccessTokenSortTest extends AbstractClosedStringEnumTest<GitLabAccessTokenSort> {

    GitLabAccessTokenSortTest() {
        super(GitLabAccessTokenSort.class, GitLabAccessTokenSort::of, GitLabAccessTokenSort::value, "unknown-value");
    }
}
