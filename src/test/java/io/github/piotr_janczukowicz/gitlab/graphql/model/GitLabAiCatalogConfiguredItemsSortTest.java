package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabAiCatalogConfiguredItemsSortTest extends AbstractClosedStringEnumTest<GitLabAiCatalogConfiguredItemsSort> {

    GitLabAiCatalogConfiguredItemsSortTest() {
        super(
                GitLabAiCatalogConfiguredItemsSort.class,
                GitLabAiCatalogConfiguredItemsSort::of,
                GitLabAiCatalogConfiguredItemsSort::value,
                "unknown-value");
    }
}
