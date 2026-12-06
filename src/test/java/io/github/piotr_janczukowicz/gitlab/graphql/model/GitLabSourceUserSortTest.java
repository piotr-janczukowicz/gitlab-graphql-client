package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabSourceUserSortTest extends AbstractClosedStringEnumTest<GitLabSourceUserSort> {

    GitLabSourceUserSortTest() {
        super(GitLabSourceUserSort.class, GitLabSourceUserSort::of, GitLabSourceUserSort::value, "unknown-value");
    }
}
