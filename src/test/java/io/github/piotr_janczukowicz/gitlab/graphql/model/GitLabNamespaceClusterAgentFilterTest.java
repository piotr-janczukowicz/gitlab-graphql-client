package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabNamespaceClusterAgentFilterTest extends AbstractClosedStringEnumTest<GitLabNamespaceClusterAgentFilter> {

    GitLabNamespaceClusterAgentFilterTest() {
        super(
                GitLabNamespaceClusterAgentFilter.class,
                GitLabNamespaceClusterAgentFilter::of,
                GitLabNamespaceClusterAgentFilter::value,
                "unknown-value");
    }
}
