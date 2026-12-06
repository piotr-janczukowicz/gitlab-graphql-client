package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabMavenUpstreamPatternTypeTest extends AbstractOpenStringEnumTest<GitLabMavenUpstreamPatternType> {

    GitLabMavenUpstreamPatternTypeTest() {
        super(
                GitLabMavenUpstreamPatternType.class,
                GitLabMavenUpstreamPatternType::of,
                GitLabMavenUpstreamPatternType::value,
                "unknown-value",
                GitLabMavenUpstreamPatternType.UNRECOGNIZED);
    }
}
