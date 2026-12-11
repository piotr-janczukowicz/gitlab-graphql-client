package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabArtifactCentralUpstreamRepositoryKindTest
        extends AbstractOpenStringEnumTest<GitLabArtifactCentralUpstreamRepositoryKind> {

    GitLabArtifactCentralUpstreamRepositoryKindTest() {
        super(
                GitLabArtifactCentralUpstreamRepositoryKind.class,
                GitLabArtifactCentralUpstreamRepositoryKind::of,
                GitLabArtifactCentralUpstreamRepositoryKind::value,
                "unknown-value",
                GitLabArtifactCentralUpstreamRepositoryKind.UNRECOGNIZED);
    }
}
