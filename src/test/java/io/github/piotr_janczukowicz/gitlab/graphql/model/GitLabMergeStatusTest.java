package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabMergeStatusTest extends AbstractOpenStringEnumTest<GitLabMergeStatus> {

    GitLabMergeStatusTest() {
        super(
                GitLabMergeStatus.class,
                GitLabMergeStatus::of,
                GitLabMergeStatus::value,
                "unknown-value",
                GitLabMergeStatus.UNRECOGNIZED);
    }
}
