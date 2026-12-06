package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabAiCatalogItemReportReasonTest extends AbstractClosedStringEnumTest<GitLabAiCatalogItemReportReason> {

    GitLabAiCatalogItemReportReasonTest() {
        super(
                GitLabAiCatalogItemReportReason.class,
                GitLabAiCatalogItemReportReason::of,
                GitLabAiCatalogItemReportReason::value,
                "unknown-value");
    }
}
