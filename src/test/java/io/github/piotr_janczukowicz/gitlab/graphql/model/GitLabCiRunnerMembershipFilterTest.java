package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabCiRunnerMembershipFilterTest extends AbstractClosedStringEnumTest<GitLabCiRunnerMembershipFilter> {

    GitLabCiRunnerMembershipFilterTest() {
        super(
                GitLabCiRunnerMembershipFilter.class,
                GitLabCiRunnerMembershipFilter::of,
                GitLabCiRunnerMembershipFilter::value,
                "unknown-value");
    }
}
