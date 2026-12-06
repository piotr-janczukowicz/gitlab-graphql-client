package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabLdapAdminRoleSyncStatusTest extends AbstractOpenStringEnumTest<GitLabLdapAdminRoleSyncStatus> {

    GitLabLdapAdminRoleSyncStatusTest() {
        super(
                GitLabLdapAdminRoleSyncStatus.class,
                GitLabLdapAdminRoleSyncStatus::of,
                GitLabLdapAdminRoleSyncStatus::value,
                "unknown-value",
                GitLabLdapAdminRoleSyncStatus.UNRECOGNIZED);
    }
}
