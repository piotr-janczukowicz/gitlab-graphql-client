package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupAiDomainSettingsFilterBuilder {

    private String search;

    private GitLabGroupAiDomainSettingsFilterBuilder() {}

    public static GitLabGroupAiDomainSettingsFilterBuilder builder() {
        return new GitLabGroupAiDomainSettingsFilterBuilder();
    }

    public static GitLabGroupAiDomainSettingsFilterBuilder builder(final GitLabGroupAiDomainSettingsFilter from) {
        return new GitLabGroupAiDomainSettingsFilterBuilder()
                .search(from.search());
    }

    public GitLabGroupAiDomainSettingsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabGroupAiDomainSettingsFilter build() {
        return new GitLabGroupAiDomainSettingsFilter(search);
    }
}
