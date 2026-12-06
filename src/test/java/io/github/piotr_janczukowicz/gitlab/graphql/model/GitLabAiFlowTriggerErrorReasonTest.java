package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabAiFlowTriggerErrorReasonTest extends AbstractOpenStringEnumTest<GitLabAiFlowTriggerErrorReason> {

    GitLabAiFlowTriggerErrorReasonTest() {
        super(
                GitLabAiFlowTriggerErrorReason.class,
                GitLabAiFlowTriggerErrorReason::of,
                GitLabAiFlowTriggerErrorReason::value,
                "unknown-value",
                GitLabAiFlowTriggerErrorReason.UNRECOGNIZED);
    }
}
