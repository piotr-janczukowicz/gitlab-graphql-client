package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabGovernPolicyEvaluationTriggerTypeTest
        extends AbstractOpenStringEnumTest<GitLabGovernPolicyEvaluationTriggerType> {

    GitLabGovernPolicyEvaluationTriggerTypeTest() {
        super(
                GitLabGovernPolicyEvaluationTriggerType.class,
                GitLabGovernPolicyEvaluationTriggerType::of,
                GitLabGovernPolicyEvaluationTriggerType::value,
                "unknown-value",
                GitLabGovernPolicyEvaluationTriggerType.UNRECOGNIZED);
    }
}
