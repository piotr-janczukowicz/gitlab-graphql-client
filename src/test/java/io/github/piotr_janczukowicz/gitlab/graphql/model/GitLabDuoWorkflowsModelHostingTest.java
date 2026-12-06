package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabDuoWorkflowsModelHostingTest extends AbstractOpenStringEnumTest<GitLabDuoWorkflowsModelHosting> {

    GitLabDuoWorkflowsModelHostingTest() {
        super(
                GitLabDuoWorkflowsModelHosting.class,
                GitLabDuoWorkflowsModelHosting::of,
                GitLabDuoWorkflowsModelHosting::value,
                "unknown-value",
                GitLabDuoWorkflowsModelHosting.UNRECOGNIZED);
    }
}
