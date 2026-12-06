package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabAlertManagementDomainFilterTest extends AbstractClosedStringEnumTest<GitLabAlertManagementDomainFilter> {

    GitLabAlertManagementDomainFilterTest() {
        super(
                GitLabAlertManagementDomainFilter.class,
                GitLabAlertManagementDomainFilter::of,
                GitLabAlertManagementDomainFilter::value,
                "unknown-value");
    }
}
