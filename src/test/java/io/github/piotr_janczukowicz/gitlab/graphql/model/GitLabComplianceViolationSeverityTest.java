package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabComplianceViolationSeverityTest extends AbstractOpenStringEnumTest<GitLabComplianceViolationSeverity> {

    GitLabComplianceViolationSeverityTest() {
        super(
                GitLabComplianceViolationSeverity.class,
                GitLabComplianceViolationSeverity::of,
                GitLabComplianceViolationSeverity::value,
                "unknown-value",
                GitLabComplianceViolationSeverity.UNRECOGNIZED);
    }
}
