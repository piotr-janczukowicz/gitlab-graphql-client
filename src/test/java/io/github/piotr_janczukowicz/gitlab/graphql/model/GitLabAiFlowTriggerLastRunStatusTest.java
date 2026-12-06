package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabAiFlowTriggerLastRunStatusTest extends AbstractClosedStringEnumTest<GitLabAiFlowTriggerLastRunStatus> {

    GitLabAiFlowTriggerLastRunStatusTest() {
        super(
                GitLabAiFlowTriggerLastRunStatus.class,
                GitLabAiFlowTriggerLastRunStatus::of,
                GitLabAiFlowTriggerLastRunStatus::value,
                "unknown-value");
    }
}
