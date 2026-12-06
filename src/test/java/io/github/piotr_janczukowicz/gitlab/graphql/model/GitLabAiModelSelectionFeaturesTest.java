package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabAiModelSelectionFeaturesTest extends AbstractClosedStringEnumTest<GitLabAiModelSelectionFeatures> {

    GitLabAiModelSelectionFeaturesTest() {
        super(
                GitLabAiModelSelectionFeatures.class,
                GitLabAiModelSelectionFeatures::of,
                GitLabAiModelSelectionFeatures::value,
                "unknown-value");
    }
}
