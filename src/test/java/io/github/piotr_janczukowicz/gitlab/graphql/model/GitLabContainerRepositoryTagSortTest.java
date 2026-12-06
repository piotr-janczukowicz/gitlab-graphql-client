package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabContainerRepositoryTagSortTest extends AbstractClosedStringEnumTest<GitLabContainerRepositoryTagSort> {

    GitLabContainerRepositoryTagSortTest() {
        super(
                GitLabContainerRepositoryTagSort.class,
                GitLabContainerRepositoryTagSort::of,
                GitLabContainerRepositoryTagSort::value,
                "unknown-value");
    }
}
