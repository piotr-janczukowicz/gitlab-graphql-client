package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabProjectSecretsManagerStatusTest extends AbstractOpenStringEnumTest<GitLabProjectSecretsManagerStatus> {

    GitLabProjectSecretsManagerStatusTest() {
        super(
                GitLabProjectSecretsManagerStatus.class,
                GitLabProjectSecretsManagerStatus::of,
                GitLabProjectSecretsManagerStatus::value,
                "unknown-value",
                GitLabProjectSecretsManagerStatus.UNRECOGNIZED);
    }
}
