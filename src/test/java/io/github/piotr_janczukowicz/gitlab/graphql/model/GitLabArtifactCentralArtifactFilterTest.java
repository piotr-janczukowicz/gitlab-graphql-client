package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabArtifactCentralArtifactFilterTest extends AbstractOpenStringEnumTest<GitLabArtifactCentralArtifactFilter> {

    GitLabArtifactCentralArtifactFilterTest() {
        super(
                GitLabArtifactCentralArtifactFilter.class,
                GitLabArtifactCentralArtifactFilter::of,
                GitLabArtifactCentralArtifactFilter::value,
                "unknown-value",
                GitLabArtifactCentralArtifactFilter.UNRECOGNIZED);
    }
}
