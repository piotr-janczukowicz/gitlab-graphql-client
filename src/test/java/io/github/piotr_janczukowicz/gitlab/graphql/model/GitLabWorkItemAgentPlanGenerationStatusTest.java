package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabWorkItemAgentPlanGenerationStatusTest
        extends AbstractOpenStringEnumTest<GitLabWorkItemAgentPlanGenerationStatus> {

    GitLabWorkItemAgentPlanGenerationStatusTest() {
        super(
                GitLabWorkItemAgentPlanGenerationStatus.class,
                GitLabWorkItemAgentPlanGenerationStatus::of,
                GitLabWorkItemAgentPlanGenerationStatus::value,
                "unknown-value",
                GitLabWorkItemAgentPlanGenerationStatus.UNRECOGNIZED);
    }
}
