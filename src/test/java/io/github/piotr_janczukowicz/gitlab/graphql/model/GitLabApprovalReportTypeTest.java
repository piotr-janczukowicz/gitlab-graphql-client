package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabApprovalReportTypeTest extends AbstractOpenStringEnumTest<GitLabApprovalReportType> {

    GitLabApprovalReportTypeTest() {
        super(
                GitLabApprovalReportType.class,
                GitLabApprovalReportType::of,
                GitLabApprovalReportType::value,
                "unknown-value",
                GitLabApprovalReportType.UNRECOGNIZED);
    }
}
