package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabDuoWorkflowDropReasonTest extends AbstractOpenStringEnumTest<GitLabDuoWorkflowDropReason> {

    GitLabDuoWorkflowDropReasonTest() {
        super(
                GitLabDuoWorkflowDropReason.class,
                GitLabDuoWorkflowDropReason::of,
                GitLabDuoWorkflowDropReason::value,
                "unknown-value",
                GitLabDuoWorkflowDropReason.UNRECOGNIZED);
    }
}
