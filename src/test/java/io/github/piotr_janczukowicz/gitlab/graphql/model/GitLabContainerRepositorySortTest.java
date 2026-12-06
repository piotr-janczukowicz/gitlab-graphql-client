package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabContainerRepositorySortTest extends AbstractClosedStringEnumTest<GitLabContainerRepositorySort> {

    GitLabContainerRepositorySortTest() {
        super(
                GitLabContainerRepositorySort.class,
                GitLabContainerRepositorySort::of,
                GitLabContainerRepositorySort::value,
                "unknown-value");
    }
}
