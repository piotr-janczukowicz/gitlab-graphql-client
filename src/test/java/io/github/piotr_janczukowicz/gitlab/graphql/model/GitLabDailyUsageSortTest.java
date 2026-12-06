package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabDailyUsageSortTest extends AbstractClosedStringEnumTest<GitLabDailyUsageSort> {

    GitLabDailyUsageSortTest() {
        super(GitLabDailyUsageSort.class, GitLabDailyUsageSort::of, GitLabDailyUsageSort::value, "unknown-value");
    }
}
