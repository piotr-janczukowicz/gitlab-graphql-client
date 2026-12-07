package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabAiGovernanceSessionUsageUnavailableReasonTest
        extends AbstractOpenStringEnumTest<GitLabAiGovernanceSessionUsageUnavailableReason> {

    GitLabAiGovernanceSessionUsageUnavailableReasonTest() {
        super(
                GitLabAiGovernanceSessionUsageUnavailableReason.class,
                GitLabAiGovernanceSessionUsageUnavailableReason::of,
                GitLabAiGovernanceSessionUsageUnavailableReason::value,
                "unknown-value",
                GitLabAiGovernanceSessionUsageUnavailableReason.UNRECOGNIZED);
    }
}
