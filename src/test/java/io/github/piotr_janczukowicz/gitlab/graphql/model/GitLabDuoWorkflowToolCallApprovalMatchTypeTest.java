package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabDuoWorkflowToolCallApprovalMatchTypeTest
        extends AbstractOpenStringEnumTest<GitLabDuoWorkflowToolCallApprovalMatchType> {

    GitLabDuoWorkflowToolCallApprovalMatchTypeTest() {
        super(
                GitLabDuoWorkflowToolCallApprovalMatchType.class,
                GitLabDuoWorkflowToolCallApprovalMatchType::of,
                GitLabDuoWorkflowToolCallApprovalMatchType::value,
                "unknown-value",
                GitLabDuoWorkflowToolCallApprovalMatchType.UNRECOGNIZED);
    }
}
