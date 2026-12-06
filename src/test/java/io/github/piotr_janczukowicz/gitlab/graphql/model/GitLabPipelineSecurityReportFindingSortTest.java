package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabPipelineSecurityReportFindingSortTest
        extends AbstractClosedStringEnumTest<GitLabPipelineSecurityReportFindingSort> {

    GitLabPipelineSecurityReportFindingSortTest() {
        super(
                GitLabPipelineSecurityReportFindingSort.class,
                GitLabPipelineSecurityReportFindingSort::of,
                GitLabPipelineSecurityReportFindingSort::value,
                "unknown-value");
    }
}
