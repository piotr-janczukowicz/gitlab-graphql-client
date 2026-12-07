package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabMergeRequestRiskLevelTest extends AbstractOpenStringEnumTest<GitLabMergeRequestRiskLevel> {

    GitLabMergeRequestRiskLevelTest() {
        super(
                GitLabMergeRequestRiskLevel.class,
                GitLabMergeRequestRiskLevel::of,
                GitLabMergeRequestRiskLevel::value,
                "unknown-value",
                GitLabMergeRequestRiskLevel.UNRECOGNIZED);
    }
}
