package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabSubscriptionUsageUserSortTest extends AbstractClosedStringEnumTest<GitLabSubscriptionUsageUserSort> {

    GitLabSubscriptionUsageUserSortTest() {
        super(
                GitLabSubscriptionUsageUserSort.class,
                GitLabSubscriptionUsageUserSort::of,
                GitLabSubscriptionUsageUserSort::value,
                "unknown-value");
    }
}
