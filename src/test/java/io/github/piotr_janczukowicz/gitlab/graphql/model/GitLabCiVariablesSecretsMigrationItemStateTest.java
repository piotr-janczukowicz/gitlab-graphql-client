package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabCiVariablesSecretsMigrationItemStateTest
        extends AbstractOpenStringEnumTest<GitLabCiVariablesSecretsMigrationItemState> {

    GitLabCiVariablesSecretsMigrationItemStateTest() {
        super(
                GitLabCiVariablesSecretsMigrationItemState.class,
                GitLabCiVariablesSecretsMigrationItemState::of,
                GitLabCiVariablesSecretsMigrationItemState::value,
                "unknown-value",
                GitLabCiVariablesSecretsMigrationItemState.UNRECOGNIZED);
    }
}
