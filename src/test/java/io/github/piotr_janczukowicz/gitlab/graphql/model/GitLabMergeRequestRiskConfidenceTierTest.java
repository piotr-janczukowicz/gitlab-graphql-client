package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabMergeRequestRiskConfidenceTierTest
        extends AbstractOpenStringEnumTest<GitLabMergeRequestRiskConfidenceTier> {

    GitLabMergeRequestRiskConfidenceTierTest() {
        super(
                GitLabMergeRequestRiskConfidenceTier.class,
                GitLabMergeRequestRiskConfidenceTier::of,
                GitLabMergeRequestRiskConfidenceTier::value,
                "unknown-value",
                GitLabMergeRequestRiskConfidenceTier.UNRECOGNIZED);
    }
}
