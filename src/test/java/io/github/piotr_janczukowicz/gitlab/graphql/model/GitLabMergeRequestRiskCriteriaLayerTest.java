package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabMergeRequestRiskCriteriaLayerTest extends AbstractOpenStringEnumTest<GitLabMergeRequestRiskCriteriaLayer> {

    GitLabMergeRequestRiskCriteriaLayerTest() {
        super(
                GitLabMergeRequestRiskCriteriaLayer.class,
                GitLabMergeRequestRiskCriteriaLayer::of,
                GitLabMergeRequestRiskCriteriaLayer::value,
                "unknown-value",
                GitLabMergeRequestRiskCriteriaLayer.UNRECOGNIZED);
    }
}
