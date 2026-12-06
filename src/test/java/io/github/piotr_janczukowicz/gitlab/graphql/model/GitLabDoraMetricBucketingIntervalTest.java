package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabDoraMetricBucketingIntervalTest extends AbstractClosedStringEnumTest<GitLabDoraMetricBucketingInterval> {

    GitLabDoraMetricBucketingIntervalTest() {
        super(
                GitLabDoraMetricBucketingInterval.class,
                GitLabDoraMetricBucketingInterval::of,
                GitLabDoraMetricBucketingInterval::value,
                "unknown-value");
    }
}
