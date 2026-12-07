package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabWorkforceSyncDefectReasonTest extends AbstractOpenStringEnumTest<GitLabWorkforceSyncDefectReason> {

    GitLabWorkforceSyncDefectReasonTest() {
        super(
                GitLabWorkforceSyncDefectReason.class,
                GitLabWorkforceSyncDefectReason::of,
                GitLabWorkforceSyncDefectReason::value,
                "unknown-value",
                GitLabWorkforceSyncDefectReason.UNRECOGNIZED);
    }
}
