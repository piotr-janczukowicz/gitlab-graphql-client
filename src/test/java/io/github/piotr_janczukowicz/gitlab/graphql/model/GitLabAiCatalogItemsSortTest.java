package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabAiCatalogItemsSortTest extends AbstractClosedStringEnumTest<GitLabAiCatalogItemsSort> {

    GitLabAiCatalogItemsSortTest() {
        super(
                GitLabAiCatalogItemsSort.class,
                GitLabAiCatalogItemsSort::of,
                GitLabAiCatalogItemsSort::value,
                "unknown-value");
    }
}
