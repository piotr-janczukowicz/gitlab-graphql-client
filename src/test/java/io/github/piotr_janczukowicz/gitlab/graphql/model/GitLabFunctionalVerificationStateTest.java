package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabFunctionalVerificationStateTest extends AbstractOpenStringEnumTest<GitLabFunctionalVerificationState> {

    GitLabFunctionalVerificationStateTest() {
        super(
                GitLabFunctionalVerificationState.class,
                GitLabFunctionalVerificationState::of,
                GitLabFunctionalVerificationState::value,
                "unknown-value",
                GitLabFunctionalVerificationState.UNRECOGNIZED);
    }
}
