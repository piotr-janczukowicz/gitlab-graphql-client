package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabSubscriptionsUserSortTest extends AbstractClosedStringEnumTest<GitLabSubscriptionsUserSort> {

    GitLabSubscriptionsUserSortTest() {
        super(
                GitLabSubscriptionsUserSort.class,
                GitLabSubscriptionsUserSort::of,
                GitLabSubscriptionsUserSort::value,
                "unknown-value");
    }
}
