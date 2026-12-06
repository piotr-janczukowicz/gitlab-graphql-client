package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabJobArtifactFileTypeTest extends AbstractOpenStringEnumTest<GitLabJobArtifactFileType> {

    GitLabJobArtifactFileTypeTest() {
        super(
                GitLabJobArtifactFileType.class,
                GitLabJobArtifactFileType::of,
                GitLabJobArtifactFileType::value,
                "unknown-value",
                GitLabJobArtifactFileType.UNRECOGNIZED);
    }
}
