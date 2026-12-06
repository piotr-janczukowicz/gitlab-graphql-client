package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabAiFlowTriggerSortTest extends AbstractClosedStringEnumTest<GitLabAiFlowTriggerSort> {

    GitLabAiFlowTriggerSortTest() {
        super(
                GitLabAiFlowTriggerSort.class,
                GitLabAiFlowTriggerSort::of,
                GitLabAiFlowTriggerSort::value,
                "unknown-value");
    }
}
