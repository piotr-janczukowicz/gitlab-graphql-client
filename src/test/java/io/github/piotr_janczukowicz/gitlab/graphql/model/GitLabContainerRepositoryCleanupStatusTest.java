package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabContainerRepositoryCleanupStatusTest
        extends AbstractOpenStringEnumTest<GitLabContainerRepositoryCleanupStatus> {

    GitLabContainerRepositoryCleanupStatusTest() {
        super(
                GitLabContainerRepositoryCleanupStatus.class,
                GitLabContainerRepositoryCleanupStatus::of,
                GitLabContainerRepositoryCleanupStatus::value,
                "unknown-value",
                GitLabContainerRepositoryCleanupStatus.UNRECOGNIZED);
    }
}
