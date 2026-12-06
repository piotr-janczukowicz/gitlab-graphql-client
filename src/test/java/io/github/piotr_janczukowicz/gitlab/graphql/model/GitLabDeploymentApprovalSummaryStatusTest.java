package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabDeploymentApprovalSummaryStatusTest
        extends AbstractOpenStringEnumTest<GitLabDeploymentApprovalSummaryStatus> {

    GitLabDeploymentApprovalSummaryStatusTest() {
        super(
                GitLabDeploymentApprovalSummaryStatus.class,
                GitLabDeploymentApprovalSummaryStatus::of,
                GitLabDeploymentApprovalSummaryStatus::value,
                "unknown-value",
                GitLabDeploymentApprovalSummaryStatus.UNRECOGNIZED);
    }
}
