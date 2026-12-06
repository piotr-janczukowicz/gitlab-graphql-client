package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabAiGovernanceToolRiskTest extends AbstractOpenStringEnumTest<GitLabAiGovernanceToolRisk> {

    GitLabAiGovernanceToolRiskTest() {
        super(
                GitLabAiGovernanceToolRisk.class,
                GitLabAiGovernanceToolRisk::of,
                GitLabAiGovernanceToolRisk::value,
                "unknown-value",
                GitLabAiGovernanceToolRisk.UNRECOGNIZED);
    }
}
