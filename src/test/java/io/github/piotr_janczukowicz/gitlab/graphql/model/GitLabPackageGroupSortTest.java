package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabPackageGroupSortTest extends AbstractClosedStringEnumTest<GitLabPackageGroupSort> {

    GitLabPackageGroupSortTest() {
        super(GitLabPackageGroupSort.class, GitLabPackageGroupSort::of, GitLabPackageGroupSort::value, "unknown-value");
    }
}
