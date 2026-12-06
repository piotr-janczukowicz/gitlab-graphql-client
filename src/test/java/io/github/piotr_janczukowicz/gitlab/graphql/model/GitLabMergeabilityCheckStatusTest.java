package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabMergeabilityCheckStatusTest extends AbstractOpenStringEnumTest<GitLabMergeabilityCheckStatus> {

    GitLabMergeabilityCheckStatusTest() {
        super(
                GitLabMergeabilityCheckStatus.class,
                GitLabMergeabilityCheckStatus::of,
                GitLabMergeabilityCheckStatus::value,
                "unknown-value",
                GitLabMergeabilityCheckStatus.UNRECOGNIZED);
    }
}
