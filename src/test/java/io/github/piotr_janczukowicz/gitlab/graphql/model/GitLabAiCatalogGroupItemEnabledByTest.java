package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabAiCatalogGroupItemEnabledByTest extends AbstractClosedStringEnumTest<GitLabAiCatalogGroupItemEnabledBy> {

    GitLabAiCatalogGroupItemEnabledByTest() {
        super(
                GitLabAiCatalogGroupItemEnabledBy.class,
                GitLabAiCatalogGroupItemEnabledBy::of,
                GitLabAiCatalogGroupItemEnabledBy::value,
                "unknown-value");
    }
}
