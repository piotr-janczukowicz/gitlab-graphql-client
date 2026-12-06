package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabArtifactRegistryVersionSortTest extends AbstractClosedStringEnumTest<GitLabArtifactRegistryVersionSort> {

    GitLabArtifactRegistryVersionSortTest() {
        super(
                GitLabArtifactRegistryVersionSort.class,
                GitLabArtifactRegistryVersionSort::of,
                GitLabArtifactRegistryVersionSort::value,
                "unknown-value");
    }
}
