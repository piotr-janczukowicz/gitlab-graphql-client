package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabOrbitIndexingPhaseTest extends AbstractOpenStringEnumTest<GitLabOrbitIndexingPhase> {

    GitLabOrbitIndexingPhaseTest() {
        super(
                GitLabOrbitIndexingPhase.class,
                GitLabOrbitIndexingPhase::of,
                GitLabOrbitIndexingPhase::value,
                "unknown-value",
                GitLabOrbitIndexingPhase.UNRECOGNIZED);
    }
}
