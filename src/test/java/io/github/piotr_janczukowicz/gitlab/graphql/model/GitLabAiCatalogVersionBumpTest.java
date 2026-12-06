package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabAiCatalogVersionBumpTest extends AbstractClosedStringEnumTest<GitLabAiCatalogVersionBump> {

    GitLabAiCatalogVersionBumpTest() {
        super(
                GitLabAiCatalogVersionBump.class,
                GitLabAiCatalogVersionBump::of,
                GitLabAiCatalogVersionBump::value,
                "unknown-value");
    }
}
