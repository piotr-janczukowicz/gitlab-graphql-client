package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabAnalyticsAggregationPeriodTest extends AbstractClosedStringEnumTest<GitLabAnalyticsAggregationPeriod> {

    GitLabAnalyticsAggregationPeriodTest() {
        super(
                GitLabAnalyticsAggregationPeriod.class,
                GitLabAnalyticsAggregationPeriod::of,
                GitLabAnalyticsAggregationPeriod::value,
                "unknown-value");
    }
}
