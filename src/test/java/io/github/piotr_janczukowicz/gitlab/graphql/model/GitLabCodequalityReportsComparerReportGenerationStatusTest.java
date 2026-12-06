package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabCodequalityReportsComparerReportGenerationStatusTest
        extends AbstractOpenStringEnumTest<GitLabCodequalityReportsComparerReportGenerationStatus> {

    GitLabCodequalityReportsComparerReportGenerationStatusTest() {
        super(
                GitLabCodequalityReportsComparerReportGenerationStatus.class,
                GitLabCodequalityReportsComparerReportGenerationStatus::of,
                GitLabCodequalityReportsComparerReportGenerationStatus::value,
                "unknown-value",
                GitLabCodequalityReportsComparerReportGenerationStatus.UNRECOGNIZED);
    }
}
