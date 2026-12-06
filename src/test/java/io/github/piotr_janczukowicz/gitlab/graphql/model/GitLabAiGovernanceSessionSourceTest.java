package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabAiGovernanceSessionSourceTest extends AbstractOpenStringEnumTest<GitLabAiGovernanceSessionSource> {

    GitLabAiGovernanceSessionSourceTest() {
        super(
                GitLabAiGovernanceSessionSource.class,
                GitLabAiGovernanceSessionSource::of,
                GitLabAiGovernanceSessionSource::value,
                "unknown-value",
                GitLabAiGovernanceSessionSource.UNRECOGNIZED);
    }
}
