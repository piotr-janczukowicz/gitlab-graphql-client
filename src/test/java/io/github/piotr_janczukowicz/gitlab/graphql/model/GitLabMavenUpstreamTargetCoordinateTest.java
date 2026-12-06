package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabMavenUpstreamTargetCoordinateTest extends AbstractOpenStringEnumTest<GitLabMavenUpstreamTargetCoordinate> {

    GitLabMavenUpstreamTargetCoordinateTest() {
        super(
                GitLabMavenUpstreamTargetCoordinate.class,
                GitLabMavenUpstreamTargetCoordinate::of,
                GitLabMavenUpstreamTargetCoordinate::value,
                "unknown-value",
                GitLabMavenUpstreamTargetCoordinate.UNRECOGNIZED);
    }
}
