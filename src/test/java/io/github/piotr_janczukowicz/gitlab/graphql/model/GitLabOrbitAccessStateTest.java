package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabOrbitAccessStateTest extends AbstractOpenStringEnumTest<GitLabOrbitAccessState> {

    GitLabOrbitAccessStateTest() {
        super(
                GitLabOrbitAccessState.class,
                GitLabOrbitAccessState::of,
                GitLabOrbitAccessState::value,
                "unknown-value",
                GitLabOrbitAccessState.UNRECOGNIZED);
    }
}
