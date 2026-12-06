package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabArtifactRegistryManifestSortTest extends AbstractClosedStringEnumTest<GitLabArtifactRegistryManifestSort> {

    GitLabArtifactRegistryManifestSortTest() {
        super(
                GitLabArtifactRegistryManifestSort.class,
                GitLabArtifactRegistryManifestSort::of,
                GitLabArtifactRegistryManifestSort::value,
                "unknown-value");
    }
}
