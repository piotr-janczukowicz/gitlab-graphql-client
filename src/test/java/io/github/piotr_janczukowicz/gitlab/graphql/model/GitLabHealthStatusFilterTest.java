package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabHealthStatusFilterTest extends AbstractClosedStringEnumTest<GitLabHealthStatusFilter> {

    GitLabHealthStatusFilterTest() {
        super(
                GitLabHealthStatusFilter.class,
                GitLabHealthStatusFilter::of,
                GitLabHealthStatusFilter::value,
                "unknown-value");
    }
}
