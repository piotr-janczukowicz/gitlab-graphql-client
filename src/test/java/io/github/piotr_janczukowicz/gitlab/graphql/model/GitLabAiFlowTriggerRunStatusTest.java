package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabAiFlowTriggerRunStatusTest extends AbstractOpenStringEnumTest<GitLabAiFlowTriggerRunStatus> {

    GitLabAiFlowTriggerRunStatusTest() {
        super(
                GitLabAiFlowTriggerRunStatus.class,
                GitLabAiFlowTriggerRunStatus::of,
                GitLabAiFlowTriggerRunStatus::value,
                "unknown-value",
                GitLabAiFlowTriggerRunStatus.UNRECOGNIZED);
    }
}
