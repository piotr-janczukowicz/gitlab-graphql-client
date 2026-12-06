package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabCiJobTokenScopeDirectionTest extends AbstractClosedStringEnumTest<GitLabCiJobTokenScopeDirection> {

    GitLabCiJobTokenScopeDirectionTest() {
        super(
                GitLabCiJobTokenScopeDirection.class,
                GitLabCiJobTokenScopeDirection::of,
                GitLabCiJobTokenScopeDirection::value,
                "unknown-value");
    }
}
