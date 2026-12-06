package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabAiCatalogFlowConfigTypeTest extends AbstractClosedStringEnumTest<GitLabAiCatalogFlowConfigType> {

    GitLabAiCatalogFlowConfigTypeTest() {
        super(
                GitLabAiCatalogFlowConfigType.class,
                GitLabAiCatalogFlowConfigType::of,
                GitLabAiCatalogFlowConfigType::value,
                "unknown-value");
    }
}
