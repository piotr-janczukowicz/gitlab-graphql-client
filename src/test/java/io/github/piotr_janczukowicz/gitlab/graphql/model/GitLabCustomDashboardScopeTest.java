package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabCustomDashboardScopeTest extends AbstractClosedStringEnumTest<GitLabCustomDashboardScope> {

    GitLabCustomDashboardScopeTest() {
        super(
                GitLabCustomDashboardScope.class,
                GitLabCustomDashboardScope::of,
                GitLabCustomDashboardScope::value,
                "unknown-value");
    }
}
