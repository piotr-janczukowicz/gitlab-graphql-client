package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabCiVariablesSecretsMigrationFailureReasonTest
        extends AbstractOpenStringEnumTest<GitLabCiVariablesSecretsMigrationFailureReason> {

    GitLabCiVariablesSecretsMigrationFailureReasonTest() {
        super(
                GitLabCiVariablesSecretsMigrationFailureReason.class,
                GitLabCiVariablesSecretsMigrationFailureReason::of,
                GitLabCiVariablesSecretsMigrationFailureReason::value,
                "unknown-value",
                GitLabCiVariablesSecretsMigrationFailureReason.UNRECOGNIZED);
    }
}
