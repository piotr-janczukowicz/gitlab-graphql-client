package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGovernPolicyLifecycleStateFilterTest
        extends AbstractClosedStringEnumTest<GitLabGovernPolicyLifecycleStateFilter> {

    GitLabGovernPolicyLifecycleStateFilterTest() {
        super(
                GitLabGovernPolicyLifecycleStateFilter.class,
                GitLabGovernPolicyLifecycleStateFilter::of,
                GitLabGovernPolicyLifecycleStateFilter::value,
                "unknown-value");
    }
}
