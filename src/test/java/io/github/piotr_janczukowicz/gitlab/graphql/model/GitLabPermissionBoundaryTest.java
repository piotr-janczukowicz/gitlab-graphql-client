package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabPermissionBoundaryTest extends AbstractOpenStringEnumTest<GitLabPermissionBoundary> {

    GitLabPermissionBoundaryTest() {
        super(
                GitLabPermissionBoundary.class,
                GitLabPermissionBoundary::of,
                GitLabPermissionBoundary::value,
                "unknown-value",
                GitLabPermissionBoundary.UNRECOGNIZED);
    }
}
