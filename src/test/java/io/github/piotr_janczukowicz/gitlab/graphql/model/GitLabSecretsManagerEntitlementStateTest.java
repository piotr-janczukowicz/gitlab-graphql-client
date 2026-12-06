package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabSecretsManagerEntitlementStateTest
        extends AbstractOpenStringEnumTest<GitLabSecretsManagerEntitlementState> {

    GitLabSecretsManagerEntitlementStateTest() {
        super(
                GitLabSecretsManagerEntitlementState.class,
                GitLabSecretsManagerEntitlementState::of,
                GitLabSecretsManagerEntitlementState::value,
                "unknown-value",
                GitLabSecretsManagerEntitlementState.UNRECOGNIZED);
    }
}
