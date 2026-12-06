package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabMergeRequestRiskContributionKindTest
        extends AbstractOpenStringEnumTest<GitLabMergeRequestRiskContributionKind> {

    GitLabMergeRequestRiskContributionKindTest() {
        super(
                GitLabMergeRequestRiskContributionKind.class,
                GitLabMergeRequestRiskContributionKind::of,
                GitLabMergeRequestRiskContributionKind::value,
                "unknown-value",
                GitLabMergeRequestRiskContributionKind.UNRECOGNIZED);
    }
}
