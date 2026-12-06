package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabComplianceFrameworkPresenceFilterTest
        extends AbstractClosedStringEnumTest<GitLabComplianceFrameworkPresenceFilter> {

    GitLabComplianceFrameworkPresenceFilterTest() {
        super(
                GitLabComplianceFrameworkPresenceFilter.class,
                GitLabComplianceFrameworkPresenceFilter::of,
                GitLabComplianceFrameworkPresenceFilter::value,
                "unknown-value");
    }
}
