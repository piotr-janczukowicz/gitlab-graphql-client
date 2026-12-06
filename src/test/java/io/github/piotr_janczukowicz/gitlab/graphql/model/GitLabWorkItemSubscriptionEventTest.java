package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabWorkItemSubscriptionEventTest extends AbstractClosedStringEnumTest<GitLabWorkItemSubscriptionEvent> {

    GitLabWorkItemSubscriptionEventTest() {
        super(
                GitLabWorkItemSubscriptionEvent.class,
                GitLabWorkItemSubscriptionEvent::of,
                GitLabWorkItemSubscriptionEvent::value,
                "unknown-value");
    }
}
