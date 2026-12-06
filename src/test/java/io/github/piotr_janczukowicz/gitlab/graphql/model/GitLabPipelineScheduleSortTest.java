package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabPipelineScheduleSortTest extends AbstractClosedStringEnumTest<GitLabPipelineScheduleSort> {

    GitLabPipelineScheduleSortTest() {
        super(
                GitLabPipelineScheduleSort.class,
                GitLabPipelineScheduleSort::of,
                GitLabPipelineScheduleSort::value,
                "unknown-value");
    }
}
