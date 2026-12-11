package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabCiVariablesSecretsMigrationStartErrorReasonTest
        extends AbstractOpenStringEnumTest<GitLabCiVariablesSecretsMigrationStartErrorReason> {

    GitLabCiVariablesSecretsMigrationStartErrorReasonTest() {
        super(
                GitLabCiVariablesSecretsMigrationStartErrorReason.class,
                GitLabCiVariablesSecretsMigrationStartErrorReason::of,
                GitLabCiVariablesSecretsMigrationStartErrorReason::value,
                "unknown-value",
                GitLabCiVariablesSecretsMigrationStartErrorReason.UNRECOGNIZED);
    }
}
