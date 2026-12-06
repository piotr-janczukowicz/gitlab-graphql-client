package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabSubscriptionsAddOnTypeTest extends AbstractClosedStringEnumTest<GitLabSubscriptionsAddOnType> {

    GitLabSubscriptionsAddOnTypeTest() {
        super(
                GitLabSubscriptionsAddOnType.class,
                GitLabSubscriptionsAddOnType::of,
                GitLabSubscriptionsAddOnType::value,
                "unknown-value");
    }
}
