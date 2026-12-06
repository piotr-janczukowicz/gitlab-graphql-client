package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabWorkItemAvailabilityActionTest extends AbstractClosedStringEnumTest<GitLabWorkItemAvailabilityAction> {

    GitLabWorkItemAvailabilityActionTest() {
        super(
                GitLabWorkItemAvailabilityAction.class,
                GitLabWorkItemAvailabilityAction::of,
                GitLabWorkItemAvailabilityAction::value,
                "unknown-value");
    }
}
