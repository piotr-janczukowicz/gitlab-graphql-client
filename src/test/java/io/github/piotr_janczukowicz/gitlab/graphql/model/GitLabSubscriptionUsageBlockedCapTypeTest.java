package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabSubscriptionUsageBlockedCapTypeTest
        extends AbstractOpenStringEnumTest<GitLabSubscriptionUsageBlockedCapType> {

    GitLabSubscriptionUsageBlockedCapTypeTest() {
        super(
                GitLabSubscriptionUsageBlockedCapType.class,
                GitLabSubscriptionUsageBlockedCapType::of,
                GitLabSubscriptionUsageBlockedCapType::value,
                "unknown-value",
                GitLabSubscriptionUsageBlockedCapType.UNRECOGNIZED);
    }
}
