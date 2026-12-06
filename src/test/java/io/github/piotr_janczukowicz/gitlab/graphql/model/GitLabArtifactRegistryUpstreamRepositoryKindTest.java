package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabArtifactRegistryUpstreamRepositoryKindTest
        extends AbstractOpenStringEnumTest<GitLabArtifactRegistryUpstreamRepositoryKind> {

    GitLabArtifactRegistryUpstreamRepositoryKindTest() {
        super(
                GitLabArtifactRegistryUpstreamRepositoryKind.class,
                GitLabArtifactRegistryUpstreamRepositoryKind::of,
                GitLabArtifactRegistryUpstreamRepositoryKind::value,
                "unknown-value",
                GitLabArtifactRegistryUpstreamRepositoryKind.UNRECOGNIZED);
    }
}
