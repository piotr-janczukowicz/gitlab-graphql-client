package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabSecurityScannerTypeTest extends AbstractOpenStringEnumTest<GitLabSecurityScannerType> {

    GitLabSecurityScannerTypeTest() {
        super(
                GitLabSecurityScannerType.class,
                GitLabSecurityScannerType::of,
                GitLabSecurityScannerType::value,
                "unknown-value",
                GitLabSecurityScannerType.UNRECOGNIZED);
    }
}
