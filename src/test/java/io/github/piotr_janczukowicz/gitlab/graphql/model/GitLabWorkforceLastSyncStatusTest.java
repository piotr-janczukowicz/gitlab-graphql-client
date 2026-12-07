package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabWorkforceLastSyncStatusTest extends AbstractOpenStringEnumTest<GitLabWorkforceLastSyncStatus> {

    GitLabWorkforceLastSyncStatusTest() {
        super(
                GitLabWorkforceLastSyncStatus.class,
                GitLabWorkforceLastSyncStatus::of,
                GitLabWorkforceLastSyncStatus::value,
                "unknown-value",
                GitLabWorkforceLastSyncStatus.UNRECOGNIZED);
    }
}
