package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabArtifactRegistryRepositorySortTest
        extends AbstractClosedStringEnumTest<GitLabArtifactRegistryRepositorySort> {

    GitLabArtifactRegistryRepositorySortTest() {
        super(
                GitLabArtifactRegistryRepositorySort.class,
                GitLabArtifactRegistryRepositorySort::of,
                GitLabArtifactRegistryRepositorySort::value,
                "unknown-value");
    }
}
