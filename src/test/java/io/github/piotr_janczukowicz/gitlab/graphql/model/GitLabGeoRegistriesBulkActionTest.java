package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGeoRegistriesBulkActionTest extends AbstractClosedStringEnumTest<GitLabGeoRegistriesBulkAction> {

    GitLabGeoRegistriesBulkActionTest() {
        super(
                GitLabGeoRegistriesBulkAction.class,
                GitLabGeoRegistriesBulkAction::of,
                GitLabGeoRegistriesBulkAction::value,
                "unknown-value");
    }
}
