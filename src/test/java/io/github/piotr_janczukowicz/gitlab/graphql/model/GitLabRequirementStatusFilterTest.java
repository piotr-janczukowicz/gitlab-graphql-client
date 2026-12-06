package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabRequirementStatusFilterTest extends AbstractClosedStringEnumTest<GitLabRequirementStatusFilter> {

    GitLabRequirementStatusFilterTest() {
        super(
                GitLabRequirementStatusFilter.class,
                GitLabRequirementStatusFilter::of,
                GitLabRequirementStatusFilter::value,
                "unknown-value");
    }
}
