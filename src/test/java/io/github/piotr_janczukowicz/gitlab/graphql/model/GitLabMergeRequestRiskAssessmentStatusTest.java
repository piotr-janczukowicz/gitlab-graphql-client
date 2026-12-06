package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabMergeRequestRiskAssessmentStatusTest
        extends AbstractOpenStringEnumTest<GitLabMergeRequestRiskAssessmentStatus> {

    GitLabMergeRequestRiskAssessmentStatusTest() {
        super(
                GitLabMergeRequestRiskAssessmentStatus.class,
                GitLabMergeRequestRiskAssessmentStatus::of,
                GitLabMergeRequestRiskAssessmentStatus::value,
                "unknown-value",
                GitLabMergeRequestRiskAssessmentStatus.UNRECOGNIZED);
    }
}
