package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabCiVariablesSecretsMigrationRunStateTest
        extends AbstractOpenStringEnumTest<GitLabCiVariablesSecretsMigrationRunState> {

    GitLabCiVariablesSecretsMigrationRunStateTest() {
        super(
                GitLabCiVariablesSecretsMigrationRunState.class,
                GitLabCiVariablesSecretsMigrationRunState::of,
                GitLabCiVariablesSecretsMigrationRunState::value,
                "unknown-value",
                GitLabCiVariablesSecretsMigrationRunState.UNRECOGNIZED);
    }
}
