package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabGroupSecretsManagerStatusTest extends AbstractOpenStringEnumTest<GitLabGroupSecretsManagerStatus> {

    GitLabGroupSecretsManagerStatusTest() {
        super(
                GitLabGroupSecretsManagerStatus.class,
                GitLabGroupSecretsManagerStatus::of,
                GitLabGroupSecretsManagerStatus::value,
                "unknown-value",
                GitLabGroupSecretsManagerStatus.UNRECOGNIZED);
    }
}
