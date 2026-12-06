package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabMemberRoleStandardPermissionTest extends AbstractOpenStringEnumTest<GitLabMemberRoleStandardPermission> {

    GitLabMemberRoleStandardPermissionTest() {
        super(
                GitLabMemberRoleStandardPermission.class,
                GitLabMemberRoleStandardPermission::of,
                GitLabMemberRoleStandardPermission::value,
                "unknown-value",
                GitLabMemberRoleStandardPermission.UNRECOGNIZED);
    }
}
