package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabComplianceStandardsAdherenceStatusTest
        extends AbstractOpenStringEnumTest<GitLabComplianceStandardsAdherenceStatus> {

    GitLabComplianceStandardsAdherenceStatusTest() {
        super(
                GitLabComplianceStandardsAdherenceStatus.class,
                GitLabComplianceStandardsAdherenceStatus::of,
                GitLabComplianceStandardsAdherenceStatus::value,
                "unknown-value",
                GitLabComplianceStandardsAdherenceStatus.UNRECOGNIZED);
    }
}
