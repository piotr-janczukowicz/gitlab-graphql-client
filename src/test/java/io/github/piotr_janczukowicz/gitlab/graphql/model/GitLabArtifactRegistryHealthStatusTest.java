package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabArtifactRegistryHealthStatusTest extends AbstractOpenStringEnumTest<GitLabArtifactRegistryHealthStatus> {

    GitLabArtifactRegistryHealthStatusTest() {
        super(
                GitLabArtifactRegistryHealthStatus.class,
                GitLabArtifactRegistryHealthStatus::of,
                GitLabArtifactRegistryHealthStatus::value,
                "unknown-value",
                GitLabArtifactRegistryHealthStatus.UNRECOGNIZED);
    }
}
