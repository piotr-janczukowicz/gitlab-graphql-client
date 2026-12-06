package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabSecurityScanProfileVariableValueTypeTest
        extends AbstractOpenStringEnumTest<GitLabSecurityScanProfileVariableValueType> {

    GitLabSecurityScanProfileVariableValueTypeTest() {
        super(
                GitLabSecurityScanProfileVariableValueType.class,
                GitLabSecurityScanProfileVariableValueType::of,
                GitLabSecurityScanProfileVariableValueType::value,
                "unknown-value",
                GitLabSecurityScanProfileVariableValueType.UNRECOGNIZED);
    }
}
