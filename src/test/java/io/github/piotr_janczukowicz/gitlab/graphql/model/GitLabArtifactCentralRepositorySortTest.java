package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabArtifactCentralRepositorySortTest
        extends AbstractClosedStringEnumTest<GitLabArtifactCentralRepositorySort> {

    GitLabArtifactCentralRepositorySortTest() {
        super(
                GitLabArtifactCentralRepositorySort.class,
                GitLabArtifactCentralRepositorySort::of,
                GitLabArtifactCentralRepositorySort::value,
                "unknown-value");
    }
}
