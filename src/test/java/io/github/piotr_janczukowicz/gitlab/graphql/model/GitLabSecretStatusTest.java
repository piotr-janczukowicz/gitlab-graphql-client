package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabSecretStatusTest extends AbstractOpenStringEnumTest<GitLabSecretStatus> {

    GitLabSecretStatusTest() {
        super(
                GitLabSecretStatus.class,
                GitLabSecretStatus::of,
                GitLabSecretStatus::value,
                "unknown-value",
                GitLabSecretStatus.UNRECOGNIZED);
    }
}
