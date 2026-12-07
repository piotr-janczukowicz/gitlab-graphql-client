package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabDuoWorkflowAgentSessionActionTest extends AbstractOpenStringEnumTest<GitLabDuoWorkflowAgentSessionAction> {

    GitLabDuoWorkflowAgentSessionActionTest() {
        super(
                GitLabDuoWorkflowAgentSessionAction.class,
                GitLabDuoWorkflowAgentSessionAction::of,
                GitLabDuoWorkflowAgentSessionAction::value,
                "unknown-value",
                GitLabDuoWorkflowAgentSessionAction.UNRECOGNIZED);
    }
}
