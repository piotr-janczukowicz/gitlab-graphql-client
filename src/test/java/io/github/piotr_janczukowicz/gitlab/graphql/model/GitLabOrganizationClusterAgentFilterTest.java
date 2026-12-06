package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabOrganizationClusterAgentFilterTest
        extends AbstractClosedStringEnumTest<GitLabOrganizationClusterAgentFilter> {

    GitLabOrganizationClusterAgentFilterTest() {
        super(
                GitLabOrganizationClusterAgentFilter.class,
                GitLabOrganizationClusterAgentFilter::of,
                GitLabOrganizationClusterAgentFilter::value,
                "unknown-value");
    }
}
