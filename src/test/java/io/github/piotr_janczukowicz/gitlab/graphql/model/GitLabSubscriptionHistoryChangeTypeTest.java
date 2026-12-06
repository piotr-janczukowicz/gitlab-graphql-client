package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabSubscriptionHistoryChangeTypeTest extends AbstractOpenStringEnumTest<GitLabSubscriptionHistoryChangeType> {

    GitLabSubscriptionHistoryChangeTypeTest() {
        super(
                GitLabSubscriptionHistoryChangeType.class,
                GitLabSubscriptionHistoryChangeType::of,
                GitLabSubscriptionHistoryChangeType::value,
                "unknown-value",
                GitLabSubscriptionHistoryChangeType.UNRECOGNIZED);
    }
}
