package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabArtifactCentralManifestSortTest extends AbstractClosedStringEnumTest<GitLabArtifactCentralManifestSort> {

    GitLabArtifactCentralManifestSortTest() {
        super(
                GitLabArtifactCentralManifestSort.class,
                GitLabArtifactCentralManifestSort::of,
                GitLabArtifactCentralManifestSort::value,
                "unknown-value");
    }
}
