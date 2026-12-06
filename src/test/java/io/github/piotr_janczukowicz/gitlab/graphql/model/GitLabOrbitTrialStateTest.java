package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabOrbitTrialStateTest extends AbstractOpenStringEnumTest<GitLabOrbitTrialState> {

    GitLabOrbitTrialStateTest() {
        super(
                GitLabOrbitTrialState.class,
                GitLabOrbitTrialState::of,
                GitLabOrbitTrialState::value,
                "unknown-value",
                GitLabOrbitTrialState.UNRECOGNIZED);
    }
}
