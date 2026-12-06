package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabValueStreamDashboardProjectLevelMetricTest
        extends AbstractClosedStringEnumTest<GitLabValueStreamDashboardProjectLevelMetric> {

    GitLabValueStreamDashboardProjectLevelMetricTest() {
        super(
                GitLabValueStreamDashboardProjectLevelMetric.class,
                GitLabValueStreamDashboardProjectLevelMetric::of,
                GitLabValueStreamDashboardProjectLevelMetric::value,
                "unknown-value");
    }
}
