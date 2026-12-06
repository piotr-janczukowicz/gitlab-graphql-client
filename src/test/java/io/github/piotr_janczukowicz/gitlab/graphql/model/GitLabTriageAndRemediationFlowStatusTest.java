package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabTriageAndRemediationFlowStatusTest
        extends AbstractOpenStringEnumTest<GitLabTriageAndRemediationFlowStatus> {

    GitLabTriageAndRemediationFlowStatusTest() {
        super(
                GitLabTriageAndRemediationFlowStatus.class,
                GitLabTriageAndRemediationFlowStatus::of,
                GitLabTriageAndRemediationFlowStatus::value,
                "unknown-value",
                GitLabTriageAndRemediationFlowStatus.UNRECOGNIZED);
    }
}
