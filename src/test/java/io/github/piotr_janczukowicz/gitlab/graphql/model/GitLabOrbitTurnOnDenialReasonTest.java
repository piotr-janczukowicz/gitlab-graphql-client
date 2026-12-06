package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabOrbitTurnOnDenialReasonTest extends AbstractOpenStringEnumTest<GitLabOrbitTurnOnDenialReason> {

    GitLabOrbitTurnOnDenialReasonTest() {
        super(
                GitLabOrbitTurnOnDenialReason.class,
                GitLabOrbitTurnOnDenialReason::of,
                GitLabOrbitTurnOnDenialReason::value,
                "unknown-value",
                GitLabOrbitTurnOnDenialReason.UNRECOGNIZED);
    }
}
