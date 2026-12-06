package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabSecretRotationStatusTest extends AbstractOpenStringEnumTest<GitLabSecretRotationStatus> {

    GitLabSecretRotationStatusTest() {
        super(
                GitLabSecretRotationStatus.class,
                GitLabSecretRotationStatus::of,
                GitLabSecretRotationStatus::value,
                "unknown-value",
                GitLabSecretRotationStatus.UNRECOGNIZED);
    }
}
