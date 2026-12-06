package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabOrbitServiceStateTest extends AbstractOpenStringEnumTest<GitLabOrbitServiceState> {

    GitLabOrbitServiceStateTest() {
        super(
                GitLabOrbitServiceState.class,
                GitLabOrbitServiceState::of,
                GitLabOrbitServiceState::value,
                "unknown-value",
                GitLabOrbitServiceState.UNRECOGNIZED);
    }
}
