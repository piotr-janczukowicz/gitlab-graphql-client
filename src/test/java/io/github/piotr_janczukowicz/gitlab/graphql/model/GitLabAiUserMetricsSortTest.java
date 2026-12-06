package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabAiUserMetricsSortTest extends AbstractClosedStringEnumTest<GitLabAiUserMetricsSort> {

    GitLabAiUserMetricsSortTest() {
        super(
                GitLabAiUserMetricsSort.class,
                GitLabAiUserMetricsSort::of,
                GitLabAiUserMetricsSort::value,
                "unknown-value");
    }
}
