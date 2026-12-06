package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabCodeQualityDegradationSeverityTest
        extends AbstractOpenStringEnumTest<GitLabCodeQualityDegradationSeverity> {

    GitLabCodeQualityDegradationSeverityTest() {
        super(
                GitLabCodeQualityDegradationSeverity.class,
                GitLabCodeQualityDegradationSeverity::of,
                GitLabCodeQualityDegradationSeverity::value,
                "unknown-value",
                GitLabCodeQualityDegradationSeverity.UNRECOGNIZED);
    }
}
