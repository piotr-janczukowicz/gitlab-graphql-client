package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabAiModelSelectionErrorCodeTest extends AbstractOpenStringEnumTest<GitLabAiModelSelectionErrorCode> {

    GitLabAiModelSelectionErrorCodeTest() {
        super(
                GitLabAiModelSelectionErrorCode.class,
                GitLabAiModelSelectionErrorCode::of,
                GitLabAiModelSelectionErrorCode::value,
                "unknown-value",
                GitLabAiModelSelectionErrorCode.UNRECOGNIZED);
    }
}
