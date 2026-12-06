package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabAnalyzerTypeForStatusTest extends AbstractOpenStringEnumTest<GitLabAnalyzerTypeForStatus> {

    GitLabAnalyzerTypeForStatusTest() {
        super(
                GitLabAnalyzerTypeForStatus.class,
                GitLabAnalyzerTypeForStatus::of,
                GitLabAnalyzerTypeForStatus::value,
                "unknown-value",
                GitLabAnalyzerTypeForStatus.UNRECOGNIZED);
    }
}
