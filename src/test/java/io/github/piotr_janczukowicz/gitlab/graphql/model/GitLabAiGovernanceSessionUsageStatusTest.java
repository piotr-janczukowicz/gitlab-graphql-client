package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabAiGovernanceSessionUsageStatusTest
        extends AbstractOpenStringEnumTest<GitLabAiGovernanceSessionUsageStatus> {

    GitLabAiGovernanceSessionUsageStatusTest() {
        super(
                GitLabAiGovernanceSessionUsageStatus.class,
                GitLabAiGovernanceSessionUsageStatus::of,
                GitLabAiGovernanceSessionUsageStatus::value,
                "unknown-value",
                GitLabAiGovernanceSessionUsageStatus.UNRECOGNIZED);
    }
}
