package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabImportSourceTest extends AbstractOpenStringEnumTest<GitLabImportSource> {

    GitLabImportSourceTest() {
        super(
                GitLabImportSource.class,
                GitLabImportSource::of,
                GitLabImportSource::value,
                "unknown-value",
                GitLabImportSource.UNRECOGNIZED);
    }
}
