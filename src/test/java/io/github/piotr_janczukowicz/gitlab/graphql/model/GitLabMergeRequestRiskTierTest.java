package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabMergeRequestRiskTierTest extends AbstractOpenStringEnumTest<GitLabMergeRequestRiskTier> {

    GitLabMergeRequestRiskTierTest() {
        super(
                GitLabMergeRequestRiskTier.class,
                GitLabMergeRequestRiskTier::of,
                GitLabMergeRequestRiskTier::value,
                "unknown-value",
                GitLabMergeRequestRiskTier.UNRECOGNIZED);
    }
}
