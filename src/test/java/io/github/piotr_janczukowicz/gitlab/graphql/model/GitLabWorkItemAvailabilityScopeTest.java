package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabWorkItemAvailabilityScopeTest extends AbstractClosedStringEnumTest<GitLabWorkItemAvailabilityScope> {

    GitLabWorkItemAvailabilityScopeTest() {
        super(
                GitLabWorkItemAvailabilityScope.class,
                GitLabWorkItemAvailabilityScope::of,
                GitLabWorkItemAvailabilityScope::value,
                "unknown-value");
    }
}
