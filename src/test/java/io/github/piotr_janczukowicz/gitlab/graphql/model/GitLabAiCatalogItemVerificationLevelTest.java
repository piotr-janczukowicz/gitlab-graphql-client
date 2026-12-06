package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabAiCatalogItemVerificationLevelTest
        extends AbstractOpenStringEnumTest<GitLabAiCatalogItemVerificationLevel> {

    GitLabAiCatalogItemVerificationLevelTest() {
        super(
                GitLabAiCatalogItemVerificationLevel.class,
                GitLabAiCatalogItemVerificationLevel::of,
                GitLabAiCatalogItemVerificationLevel::value,
                "unknown-value",
                GitLabAiCatalogItemVerificationLevel.UNRECOGNIZED);
    }
}
