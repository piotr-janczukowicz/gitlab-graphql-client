package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupPermissionTest extends AbstractClosedStringEnumTest<GitLabGroupPermission> {

    GitLabGroupPermissionTest() {
        super(GitLabGroupPermission.class, GitLabGroupPermission::of, GitLabGroupPermission::value, "unknown-value");
    }
}
