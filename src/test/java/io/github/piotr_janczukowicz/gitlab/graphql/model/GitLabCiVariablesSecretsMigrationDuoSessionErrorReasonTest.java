package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabCiVariablesSecretsMigrationDuoSessionErrorReasonTest
        extends AbstractOpenStringEnumTest<GitLabCiVariablesSecretsMigrationDuoSessionErrorReason> {

    GitLabCiVariablesSecretsMigrationDuoSessionErrorReasonTest() {
        super(
                GitLabCiVariablesSecretsMigrationDuoSessionErrorReason.class,
                GitLabCiVariablesSecretsMigrationDuoSessionErrorReason::of,
                GitLabCiVariablesSecretsMigrationDuoSessionErrorReason::value,
                "unknown-value",
                GitLabCiVariablesSecretsMigrationDuoSessionErrorReason.UNRECOGNIZED);
    }
}
