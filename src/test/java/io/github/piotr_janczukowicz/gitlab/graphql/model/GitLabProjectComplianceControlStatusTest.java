package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabProjectComplianceControlStatusTest
        extends AbstractOpenStringEnumTest<GitLabProjectComplianceControlStatus> {

    GitLabProjectComplianceControlStatusTest() {
        super(
                GitLabProjectComplianceControlStatus.class,
                GitLabProjectComplianceControlStatus::of,
                GitLabProjectComplianceControlStatus::value,
                "unknown-value",
                GitLabProjectComplianceControlStatus.UNRECOGNIZED);
    }
}
