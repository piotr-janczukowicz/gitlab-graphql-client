package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupVirtualRegistriesPackagesMavenUpstreamsFilterBuilder {

    private String upstreamName;

    private GitLabGroupVirtualRegistriesPackagesMavenUpstreamsFilterBuilder() {}

    public static GitLabGroupVirtualRegistriesPackagesMavenUpstreamsFilterBuilder builder() {
        return new GitLabGroupVirtualRegistriesPackagesMavenUpstreamsFilterBuilder();
    }

    public static GitLabGroupVirtualRegistriesPackagesMavenUpstreamsFilterBuilder builder(final GitLabGroupVirtualRegistriesPackagesMavenUpstreamsFilter from) {
        return new GitLabGroupVirtualRegistriesPackagesMavenUpstreamsFilterBuilder()
                .upstreamName(from.upstreamName());
    }

    public GitLabGroupVirtualRegistriesPackagesMavenUpstreamsFilterBuilder upstreamName(final String upstreamName) {
        this.upstreamName = upstreamName;
        return this;
    }

    public GitLabGroupVirtualRegistriesPackagesMavenUpstreamsFilter build() {
        return new GitLabGroupVirtualRegistriesPackagesMavenUpstreamsFilter(upstreamName);
    }
}
