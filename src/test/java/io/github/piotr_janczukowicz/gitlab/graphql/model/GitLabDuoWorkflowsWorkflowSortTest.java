package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabDuoWorkflowsWorkflowSortTest extends AbstractClosedStringEnumTest<GitLabDuoWorkflowsWorkflowSort> {

    GitLabDuoWorkflowsWorkflowSortTest() {
        super(
                GitLabDuoWorkflowsWorkflowSort.class,
                GitLabDuoWorkflowsWorkflowSort::of,
                GitLabDuoWorkflowsWorkflowSort::value,
                "unknown-value");
    }
}
