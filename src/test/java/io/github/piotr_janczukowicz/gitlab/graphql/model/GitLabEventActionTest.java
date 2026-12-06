package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabEventActionTest extends AbstractOpenStringEnumTest<GitLabEventAction> {

    GitLabEventActionTest() {
        super(
                GitLabEventAction.class,
                GitLabEventAction::of,
                GitLabEventAction::value,
                "unknown-value",
                GitLabEventAction.UNRECOGNIZED);
    }
}
