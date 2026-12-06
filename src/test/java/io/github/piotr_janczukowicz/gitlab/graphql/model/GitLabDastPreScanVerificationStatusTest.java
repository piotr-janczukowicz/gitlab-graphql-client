package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabDastPreScanVerificationStatusTest extends AbstractOpenStringEnumTest<GitLabDastPreScanVerificationStatus> {

    GitLabDastPreScanVerificationStatusTest() {
        super(
                GitLabDastPreScanVerificationStatus.class,
                GitLabDastPreScanVerificationStatus::of,
                GitLabDastPreScanVerificationStatus::value,
                "unknown-value",
                GitLabDastPreScanVerificationStatus.UNRECOGNIZED);
    }
}
