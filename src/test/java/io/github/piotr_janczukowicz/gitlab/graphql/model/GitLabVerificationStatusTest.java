package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabVerificationStatusTest extends AbstractOpenStringEnumTest<GitLabVerificationStatus> {

    GitLabVerificationStatusTest() {
        super(
                GitLabVerificationStatus.class,
                GitLabVerificationStatus::of,
                GitLabVerificationStatus::value,
                "unknown-value",
                GitLabVerificationStatus.UNRECOGNIZED);
    }
}
