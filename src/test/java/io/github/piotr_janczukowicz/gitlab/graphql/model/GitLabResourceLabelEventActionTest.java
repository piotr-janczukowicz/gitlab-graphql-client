package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabResourceLabelEventActionTest extends AbstractOpenStringEnumTest<GitLabResourceLabelEventAction> {

    GitLabResourceLabelEventActionTest() {
        super(
                GitLabResourceLabelEventAction.class,
                GitLabResourceLabelEventAction::of,
                GitLabResourceLabelEventAction::value,
                "unknown-value",
                GitLabResourceLabelEventAction.UNRECOGNIZED);
    }
}
