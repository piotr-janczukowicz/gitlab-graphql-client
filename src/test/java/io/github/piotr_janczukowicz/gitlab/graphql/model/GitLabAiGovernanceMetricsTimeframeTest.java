package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabAiGovernanceMetricsTimeframeTest extends AbstractClosedStringEnumTest<GitLabAiGovernanceMetricsTimeframe> {

    GitLabAiGovernanceMetricsTimeframeTest() {
        super(
                GitLabAiGovernanceMetricsTimeframe.class,
                GitLabAiGovernanceMetricsTimeframe::of,
                GitLabAiGovernanceMetricsTimeframe::value,
                "unknown-value");
    }
}
