package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabSecurityScanEstimateStateTest extends AbstractOpenStringEnumTest<GitLabSecurityScanEstimateState> {

    GitLabSecurityScanEstimateStateTest() {
        super(
                GitLabSecurityScanEstimateState.class,
                GitLabSecurityScanEstimateState::of,
                GitLabSecurityScanEstimateState::value,
                "unknown-value",
                GitLabSecurityScanEstimateState.UNRECOGNIZED);
    }
}
