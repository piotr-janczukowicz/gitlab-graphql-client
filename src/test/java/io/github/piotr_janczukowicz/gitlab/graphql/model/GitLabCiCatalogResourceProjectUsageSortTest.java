package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabCiCatalogResourceProjectUsageSortTest
        extends AbstractClosedStringEnumTest<GitLabCiCatalogResourceProjectUsageSort> {

    GitLabCiCatalogResourceProjectUsageSortTest() {
        super(
                GitLabCiCatalogResourceProjectUsageSort.class,
                GitLabCiCatalogResourceProjectUsageSort::of,
                GitLabCiCatalogResourceProjectUsageSort::value,
                "unknown-value");
    }
}
