package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabDetailedMergeStatusTest extends AbstractOpenStringEnumTest<GitLabDetailedMergeStatus> {

    GitLabDetailedMergeStatusTest() {
        super(
                GitLabDetailedMergeStatus.class,
                GitLabDetailedMergeStatus::of,
                GitLabDetailedMergeStatus::value,
                "unknown-value",
                GitLabDetailedMergeStatus.UNRECOGNIZED);
    }
}
