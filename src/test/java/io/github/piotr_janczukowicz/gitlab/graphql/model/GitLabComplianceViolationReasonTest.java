package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabComplianceViolationReasonTest extends AbstractOpenStringEnumTest<GitLabComplianceViolationReason> {

    GitLabComplianceViolationReasonTest() {
        super(
                GitLabComplianceViolationReason.class,
                GitLabComplianceViolationReason::of,
                GitLabComplianceViolationReason::value,
                "unknown-value",
                GitLabComplianceViolationReason.UNRECOGNIZED);
    }
}
