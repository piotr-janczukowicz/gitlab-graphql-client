package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabSecurityAiFlowFeedbackSentimentTest
        extends AbstractClosedStringEnumTest<GitLabSecurityAiFlowFeedbackSentiment> {

    GitLabSecurityAiFlowFeedbackSentimentTest() {
        super(
                GitLabSecurityAiFlowFeedbackSentiment.class,
                GitLabSecurityAiFlowFeedbackSentiment::of,
                GitLabSecurityAiFlowFeedbackSentiment::value,
                "unknown-value");
    }
}
