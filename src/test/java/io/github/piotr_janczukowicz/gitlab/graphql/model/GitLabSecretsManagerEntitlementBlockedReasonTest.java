package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabSecretsManagerEntitlementBlockedReasonTest
        extends AbstractOpenStringEnumTest<GitLabSecretsManagerEntitlementBlockedReason> {

    GitLabSecretsManagerEntitlementBlockedReasonTest() {
        super(
                GitLabSecretsManagerEntitlementBlockedReason.class,
                GitLabSecretsManagerEntitlementBlockedReason::of,
                GitLabSecretsManagerEntitlementBlockedReason::value,
                "unknown-value",
                GitLabSecretsManagerEntitlementBlockedReason.UNRECOGNIZED);
    }
}
