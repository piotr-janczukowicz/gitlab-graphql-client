package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabPolicyStatusTest extends AbstractOpenStringEnumTest<GitLabPolicyStatus> {

    GitLabPolicyStatusTest() {
        super(
                GitLabPolicyStatus.class,
                GitLabPolicyStatus::of,
                GitLabPolicyStatus::value,
                "unknown-value",
                GitLabPolicyStatus.UNRECOGNIZED);
    }
}
