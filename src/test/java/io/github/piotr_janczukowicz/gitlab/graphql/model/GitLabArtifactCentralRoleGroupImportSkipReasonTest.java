package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabArtifactCentralRoleGroupImportSkipReasonTest
        extends AbstractOpenStringEnumTest<GitLabArtifactCentralRoleGroupImportSkipReason> {

    GitLabArtifactCentralRoleGroupImportSkipReasonTest() {
        super(
                GitLabArtifactCentralRoleGroupImportSkipReason.class,
                GitLabArtifactCentralRoleGroupImportSkipReason::of,
                GitLabArtifactCentralRoleGroupImportSkipReason::value,
                "unknown-value",
                GitLabArtifactCentralRoleGroupImportSkipReason.UNRECOGNIZED);
    }
}
