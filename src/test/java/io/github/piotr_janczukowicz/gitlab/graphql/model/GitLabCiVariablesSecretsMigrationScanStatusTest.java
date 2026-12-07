package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabCiVariablesSecretsMigrationScanStatusTest
        extends AbstractOpenStringEnumTest<GitLabCiVariablesSecretsMigrationScanStatus> {

    GitLabCiVariablesSecretsMigrationScanStatusTest() {
        super(
                GitLabCiVariablesSecretsMigrationScanStatus.class,
                GitLabCiVariablesSecretsMigrationScanStatus::of,
                GitLabCiVariablesSecretsMigrationScanStatus::value,
                "unknown-value",
                GitLabCiVariablesSecretsMigrationScanStatus.UNRECOGNIZED);
    }
}
