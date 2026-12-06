package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabSubscriptionsUserRoleTest extends AbstractClosedStringEnumTest<GitLabSubscriptionsUserRole> {

    GitLabSubscriptionsUserRoleTest() {
        super(
                GitLabSubscriptionsUserRole.class,
                GitLabSubscriptionsUserRole::of,
                GitLabSubscriptionsUserRole::value,
                "unknown-value");
    }
}
