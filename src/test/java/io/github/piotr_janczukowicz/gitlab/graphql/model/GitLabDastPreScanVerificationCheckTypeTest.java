package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabDastPreScanVerificationCheckTypeTest
        extends AbstractOpenStringEnumTest<GitLabDastPreScanVerificationCheckType> {

    GitLabDastPreScanVerificationCheckTypeTest() {
        super(
                GitLabDastPreScanVerificationCheckType.class,
                GitLabDastPreScanVerificationCheckType::of,
                GitLabDastPreScanVerificationCheckType::value,
                "unknown-value",
                GitLabDastPreScanVerificationCheckType.UNRECOGNIZED);
    }
}
