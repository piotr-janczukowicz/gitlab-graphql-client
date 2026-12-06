package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabCiCatalogResourceScopeTest extends AbstractClosedStringEnumTest<GitLabCiCatalogResourceScope> {

    GitLabCiCatalogResourceScopeTest() {
        super(
                GitLabCiCatalogResourceScope.class,
                GitLabCiCatalogResourceScope::of,
                GitLabCiCatalogResourceScope::value,
                "unknown-value");
    }
}
