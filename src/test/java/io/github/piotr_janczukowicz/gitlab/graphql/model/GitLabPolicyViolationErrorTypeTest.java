package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabPolicyViolationErrorTypeTest extends AbstractOpenStringEnumTest<GitLabPolicyViolationErrorType> {

    GitLabPolicyViolationErrorTypeTest() {
        super(
                GitLabPolicyViolationErrorType.class,
                GitLabPolicyViolationErrorType::of,
                GitLabPolicyViolationErrorType::value,
                "unknown-value",
                GitLabPolicyViolationErrorType.UNRECOGNIZED);
    }
}
