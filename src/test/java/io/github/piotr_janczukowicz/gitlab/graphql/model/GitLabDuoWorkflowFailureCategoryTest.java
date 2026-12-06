package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabDuoWorkflowFailureCategoryTest extends AbstractOpenStringEnumTest<GitLabDuoWorkflowFailureCategory> {

    GitLabDuoWorkflowFailureCategoryTest() {
        super(
                GitLabDuoWorkflowFailureCategory.class,
                GitLabDuoWorkflowFailureCategory::of,
                GitLabDuoWorkflowFailureCategory::value,
                "unknown-value",
                GitLabDuoWorkflowFailureCategory.UNRECOGNIZED);
    }
}
