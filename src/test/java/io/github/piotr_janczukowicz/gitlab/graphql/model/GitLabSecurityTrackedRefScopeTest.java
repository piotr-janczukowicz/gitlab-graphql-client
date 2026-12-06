package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabSecurityTrackedRefScopeTest extends AbstractClosedStringEnumTest<GitLabSecurityTrackedRefScope> {

    GitLabSecurityTrackedRefScopeTest() {
        super(
                GitLabSecurityTrackedRefScope.class,
                GitLabSecurityTrackedRefScope::of,
                GitLabSecurityTrackedRefScope::value,
                "unknown-value");
    }
}
