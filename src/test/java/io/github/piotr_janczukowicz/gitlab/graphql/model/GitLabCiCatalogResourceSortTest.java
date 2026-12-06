package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabCiCatalogResourceSortTest extends AbstractClosedStringEnumTest<GitLabCiCatalogResourceSort> {

    GitLabCiCatalogResourceSortTest() {
        super(
                GitLabCiCatalogResourceSort.class,
                GitLabCiCatalogResourceSort::of,
                GitLabCiCatalogResourceSort::value,
                "unknown-value");
    }
}
