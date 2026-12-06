package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabMemberRolePermissionTest extends AbstractClosedStringEnumTest<GitLabMemberRolePermission> {

    GitLabMemberRolePermissionTest() {
        super(
                GitLabMemberRolePermission.class,
                GitLabMemberRolePermission::of,
                GitLabMemberRolePermission::value,
                "unknown-value");
    }
}
