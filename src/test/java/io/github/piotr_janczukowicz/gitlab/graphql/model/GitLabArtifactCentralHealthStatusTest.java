package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabArtifactCentralHealthStatusTest extends AbstractOpenStringEnumTest<GitLabArtifactCentralHealthStatus> {

    GitLabArtifactCentralHealthStatusTest() {
        super(
                GitLabArtifactCentralHealthStatus.class,
                GitLabArtifactCentralHealthStatus::of,
                GitLabArtifactCentralHealthStatus::value,
                "unknown-value",
                GitLabArtifactCentralHealthStatus.UNRECOGNIZED);
    }
}
