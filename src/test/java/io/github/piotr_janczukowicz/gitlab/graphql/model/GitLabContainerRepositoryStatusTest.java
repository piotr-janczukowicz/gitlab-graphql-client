package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabContainerRepositoryStatusTest extends AbstractOpenStringEnumTest<GitLabContainerRepositoryStatus> {

    GitLabContainerRepositoryStatusTest() {
        super(
                GitLabContainerRepositoryStatus.class,
                GitLabContainerRepositoryStatus::of,
                GitLabContainerRepositoryStatus::value,
                "unknown-value",
                GitLabContainerRepositoryStatus.UNRECOGNIZED);
    }
}
