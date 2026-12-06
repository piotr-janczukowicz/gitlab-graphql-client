package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabWorkItemAgentPlanReadinessScoreStatusTest
        extends AbstractOpenStringEnumTest<GitLabWorkItemAgentPlanReadinessScoreStatus> {

    GitLabWorkItemAgentPlanReadinessScoreStatusTest() {
        super(
                GitLabWorkItemAgentPlanReadinessScoreStatus.class,
                GitLabWorkItemAgentPlanReadinessScoreStatus::of,
                GitLabWorkItemAgentPlanReadinessScoreStatus::value,
                "unknown-value",
                GitLabWorkItemAgentPlanReadinessScoreStatus.UNRECOGNIZED);
    }
}
