package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabDuoWorkflowToolCallApprovalSourceTest
        extends AbstractClosedStringEnumTest<GitLabDuoWorkflowToolCallApprovalSource> {

    GitLabDuoWorkflowToolCallApprovalSourceTest() {
        super(
                GitLabDuoWorkflowToolCallApprovalSource.class,
                GitLabDuoWorkflowToolCallApprovalSource::of,
                GitLabDuoWorkflowToolCallApprovalSource::value,
                "unknown-value");
    }
}
