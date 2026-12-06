package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGeoRegistryActionTest extends AbstractClosedStringEnumTest<GitLabGeoRegistryAction> {

    GitLabGeoRegistryActionTest() {
        super(
                GitLabGeoRegistryAction.class,
                GitLabGeoRegistryAction::of,
                GitLabGeoRegistryAction::value,
                "unknown-value");
    }
}
