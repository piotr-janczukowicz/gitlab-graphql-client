package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabOrbitIndexingStateTest extends AbstractOpenStringEnumTest<GitLabOrbitIndexingState> {

    GitLabOrbitIndexingStateTest() {
        super(
                GitLabOrbitIndexingState.class,
                GitLabOrbitIndexingState::of,
                GitLabOrbitIndexingState::value,
                "unknown-value",
                GitLabOrbitIndexingState.UNRECOGNIZED);
    }
}
