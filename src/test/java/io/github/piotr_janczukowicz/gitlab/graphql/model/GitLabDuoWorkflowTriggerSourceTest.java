package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabDuoWorkflowTriggerSourceTest extends AbstractOpenStringEnumTest<GitLabDuoWorkflowTriggerSource> {

    GitLabDuoWorkflowTriggerSourceTest() {
        super(
                GitLabDuoWorkflowTriggerSource.class,
                GitLabDuoWorkflowTriggerSource::of,
                GitLabDuoWorkflowTriggerSource::value,
                "unknown-value",
                GitLabDuoWorkflowTriggerSource.UNRECOGNIZED);
    }
}
