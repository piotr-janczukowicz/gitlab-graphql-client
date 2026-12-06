package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabMergeRequestConflictStatusTest extends AbstractOpenStringEnumTest<GitLabMergeRequestConflictStatus> {

    GitLabMergeRequestConflictStatusTest() {
        super(
                GitLabMergeRequestConflictStatus.class,
                GitLabMergeRequestConflictStatus::of,
                GitLabMergeRequestConflictStatus::value,
                "unknown-value",
                GitLabMergeRequestConflictStatus.UNRECOGNIZED);
    }
}
