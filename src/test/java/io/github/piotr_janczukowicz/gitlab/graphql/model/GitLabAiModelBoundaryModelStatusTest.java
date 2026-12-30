package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabAiModelBoundaryModelStatusTest extends AbstractOpenStringEnumTest<GitLabAiModelBoundaryModelStatus> {

    GitLabAiModelBoundaryModelStatusTest() {
        super(
                GitLabAiModelBoundaryModelStatus.class,
                GitLabAiModelBoundaryModelStatus::of,
                GitLabAiModelBoundaryModelStatus::value,
                "unknown-value",
                GitLabAiModelBoundaryModelStatus.UNRECOGNIZED);
    }
}
