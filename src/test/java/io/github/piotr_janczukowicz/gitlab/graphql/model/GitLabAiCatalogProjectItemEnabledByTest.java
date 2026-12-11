package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabAiCatalogProjectItemEnabledByTest
        extends AbstractClosedStringEnumTest<GitLabAiCatalogProjectItemEnabledBy> {

    GitLabAiCatalogProjectItemEnabledByTest() {
        super(
                GitLabAiCatalogProjectItemEnabledBy.class,
                GitLabAiCatalogProjectItemEnabledBy::of,
                GitLabAiCatalogProjectItemEnabledBy::value,
                "unknown-value");
    }
}
