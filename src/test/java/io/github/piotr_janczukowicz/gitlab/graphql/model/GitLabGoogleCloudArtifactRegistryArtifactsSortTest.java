package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGoogleCloudArtifactRegistryArtifactsSortTest
        extends AbstractClosedStringEnumTest<GitLabGoogleCloudArtifactRegistryArtifactsSort> {

    GitLabGoogleCloudArtifactRegistryArtifactsSortTest() {
        super(
                GitLabGoogleCloudArtifactRegistryArtifactsSort.class,
                GitLabGoogleCloudArtifactRegistryArtifactsSort::of,
                GitLabGoogleCloudArtifactRegistryArtifactsSort::value,
                "unknown-value");
    }
}
