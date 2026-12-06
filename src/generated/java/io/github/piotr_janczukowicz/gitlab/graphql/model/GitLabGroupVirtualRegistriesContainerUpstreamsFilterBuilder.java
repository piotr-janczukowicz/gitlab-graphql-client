package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupVirtualRegistriesContainerUpstreamsFilterBuilder {

    private String upstreamName;

    private GitLabGroupVirtualRegistriesContainerUpstreamsFilterBuilder() {}

    public static GitLabGroupVirtualRegistriesContainerUpstreamsFilterBuilder builder() {
        return new GitLabGroupVirtualRegistriesContainerUpstreamsFilterBuilder();
    }

    public static GitLabGroupVirtualRegistriesContainerUpstreamsFilterBuilder builder(final GitLabGroupVirtualRegistriesContainerUpstreamsFilter from) {
        return new GitLabGroupVirtualRegistriesContainerUpstreamsFilterBuilder()
                .upstreamName(from.upstreamName());
    }

    public GitLabGroupVirtualRegistriesContainerUpstreamsFilterBuilder upstreamName(final String upstreamName) {
        this.upstreamName = upstreamName;
        return this;
    }

    public GitLabGroupVirtualRegistriesContainerUpstreamsFilter build() {
        return new GitLabGroupVirtualRegistriesContainerUpstreamsFilter(upstreamName);
    }
}
