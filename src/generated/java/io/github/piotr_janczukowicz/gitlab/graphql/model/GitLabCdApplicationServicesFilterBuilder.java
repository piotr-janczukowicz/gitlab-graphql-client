package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCdApplicationServicesFilterBuilder {

    private String search;

    private GitLabCdApplicationServicesFilterBuilder() {}

    public static GitLabCdApplicationServicesFilterBuilder builder() {
        return new GitLabCdApplicationServicesFilterBuilder();
    }

    public static GitLabCdApplicationServicesFilterBuilder builder(final GitLabCdApplicationServicesFilter from) {
        return new GitLabCdApplicationServicesFilterBuilder()
                .search(from.search());
    }

    public GitLabCdApplicationServicesFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabCdApplicationServicesFilter build() {
        return new GitLabCdApplicationServicesFilter(search);
    }
}
