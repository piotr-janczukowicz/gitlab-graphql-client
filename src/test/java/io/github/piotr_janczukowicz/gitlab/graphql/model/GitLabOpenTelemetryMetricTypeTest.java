package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabOpenTelemetryMetricTypeTest extends AbstractClosedStringEnumTest<GitLabOpenTelemetryMetricType> {

    GitLabOpenTelemetryMetricTypeTest() {
        super(
                GitLabOpenTelemetryMetricType.class,
                GitLabOpenTelemetryMetricType::of,
                GitLabOpenTelemetryMetricType::value,
                "unknown-value");
    }
}
