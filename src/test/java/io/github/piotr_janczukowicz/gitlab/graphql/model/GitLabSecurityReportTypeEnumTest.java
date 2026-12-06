package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabSecurityReportTypeEnumTest extends AbstractClosedStringEnumTest<GitLabSecurityReportTypeEnum> {

    GitLabSecurityReportTypeEnumTest() {
        super(
                GitLabSecurityReportTypeEnum.class,
                GitLabSecurityReportTypeEnum::of,
                GitLabSecurityReportTypeEnum::value,
                "unknown-value");
    }
}
