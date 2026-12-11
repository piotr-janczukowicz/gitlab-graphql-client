package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabArtifactCentralVersionSortTest extends AbstractClosedStringEnumTest<GitLabArtifactCentralVersionSort> {

    GitLabArtifactCentralVersionSortTest() {
        super(
                GitLabArtifactCentralVersionSort.class,
                GitLabArtifactCentralVersionSort::of,
                GitLabArtifactCentralVersionSort::value,
                "unknown-value");
    }
}
