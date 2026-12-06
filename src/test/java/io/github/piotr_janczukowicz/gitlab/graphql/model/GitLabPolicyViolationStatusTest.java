package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabPolicyViolationStatusTest extends AbstractOpenStringEnumTest<GitLabPolicyViolationStatus> {

    GitLabPolicyViolationStatusTest() {
        super(
                GitLabPolicyViolationStatus.class,
                GitLabPolicyViolationStatus::of,
                GitLabPolicyViolationStatus::value,
                "unknown-value",
                GitLabPolicyViolationStatus.UNRECOGNIZED);
    }
}
