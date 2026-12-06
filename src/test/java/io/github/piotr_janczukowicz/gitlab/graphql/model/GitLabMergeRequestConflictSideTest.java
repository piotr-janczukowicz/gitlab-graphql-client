package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabMergeRequestConflictSideTest extends AbstractClosedStringEnumTest<GitLabMergeRequestConflictSide> {

    GitLabMergeRequestConflictSideTest() {
        super(
                GitLabMergeRequestConflictSide.class,
                GitLabMergeRequestConflictSide::of,
                GitLabMergeRequestConflictSide::value,
                "unknown-value");
    }
}
