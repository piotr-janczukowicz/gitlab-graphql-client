package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabPipelineAnalyticsJobStatusTest extends AbstractClosedStringEnumTest<GitLabPipelineAnalyticsJobStatus> {

    GitLabPipelineAnalyticsJobStatusTest() {
        super(
                GitLabPipelineAnalyticsJobStatus.class,
                GitLabPipelineAnalyticsJobStatus::of,
                GitLabPipelineAnalyticsJobStatus::value,
                "unknown-value");
    }
}
