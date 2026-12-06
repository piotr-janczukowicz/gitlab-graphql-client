package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabSecretsManagerWriteDenialReasonTest
        extends AbstractOpenStringEnumTest<GitLabSecretsManagerWriteDenialReason> {

    GitLabSecretsManagerWriteDenialReasonTest() {
        super(
                GitLabSecretsManagerWriteDenialReason.class,
                GitLabSecretsManagerWriteDenialReason::of,
                GitLabSecretsManagerWriteDenialReason::value,
                "unknown-value",
                GitLabSecretsManagerWriteDenialReason.UNRECOGNIZED);
    }
}
