package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabPolicyScheduleTestRunStateTest extends AbstractOpenStringEnumTest<GitLabPolicyScheduleTestRunState> {

    GitLabPolicyScheduleTestRunStateTest() {
        super(
                GitLabPolicyScheduleTestRunState.class,
                GitLabPolicyScheduleTestRunState::of,
                GitLabPolicyScheduleTestRunState::value,
                "unknown-value",
                GitLabPolicyScheduleTestRunState.UNRECOGNIZED);
    }
}
