package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabCiCatalogBundledResourceSortTest extends AbstractClosedStringEnumTest<GitLabCiCatalogBundledResourceSort> {

    GitLabCiCatalogBundledResourceSortTest() {
        super(
                GitLabCiCatalogBundledResourceSort.class,
                GitLabCiCatalogBundledResourceSort::of,
                GitLabCiCatalogBundledResourceSort::value,
                "unknown-value");
    }
}
