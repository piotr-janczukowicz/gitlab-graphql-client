package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabComparableSecurityReportTypeTest extends AbstractClosedStringEnumTest<GitLabComparableSecurityReportType> {

    GitLabComparableSecurityReportTypeTest() {
        super(
                GitLabComparableSecurityReportType.class,
                GitLabComparableSecurityReportType::of,
                GitLabComparableSecurityReportType::value,
                "unknown-value");
    }
}
