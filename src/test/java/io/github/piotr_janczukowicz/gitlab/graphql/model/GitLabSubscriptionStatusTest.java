package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabSubscriptionStatusTest extends AbstractClosedStringEnumTest<GitLabSubscriptionStatus> {

    GitLabSubscriptionStatusTest() {
        super(
                GitLabSubscriptionStatus.class,
                GitLabSubscriptionStatus::of,
                GitLabSubscriptionStatus::value,
                "unknown-value");
    }
}
