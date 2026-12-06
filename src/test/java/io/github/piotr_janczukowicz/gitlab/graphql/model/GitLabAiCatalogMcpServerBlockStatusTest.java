package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabAiCatalogMcpServerBlockStatusTest extends AbstractOpenStringEnumTest<GitLabAiCatalogMcpServerBlockStatus> {

    GitLabAiCatalogMcpServerBlockStatusTest() {
        super(
                GitLabAiCatalogMcpServerBlockStatus.class,
                GitLabAiCatalogMcpServerBlockStatus::of,
                GitLabAiCatalogMcpServerBlockStatus::value,
                "unknown-value",
                GitLabAiCatalogMcpServerBlockStatus.UNRECOGNIZED);
    }
}
