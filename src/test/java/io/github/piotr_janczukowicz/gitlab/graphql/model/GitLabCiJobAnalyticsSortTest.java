package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabCiJobAnalyticsSortTest extends AbstractClosedStringEnumTest<GitLabCiJobAnalyticsSort> {

    GitLabCiJobAnalyticsSortTest() {
        super(
                GitLabCiJobAnalyticsSort.class,
                GitLabCiJobAnalyticsSort::of,
                GitLabCiJobAnalyticsSort::value,
                "unknown-value");
    }
}
