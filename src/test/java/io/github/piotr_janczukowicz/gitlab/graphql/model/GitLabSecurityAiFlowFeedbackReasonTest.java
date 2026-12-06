package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabSecurityAiFlowFeedbackReasonTest extends AbstractClosedStringEnumTest<GitLabSecurityAiFlowFeedbackReason> {

    GitLabSecurityAiFlowFeedbackReasonTest() {
        super(
                GitLabSecurityAiFlowFeedbackReason.class,
                GitLabSecurityAiFlowFeedbackReason::of,
                GitLabSecurityAiFlowFeedbackReason::value,
                "unknown-value");
    }
}
