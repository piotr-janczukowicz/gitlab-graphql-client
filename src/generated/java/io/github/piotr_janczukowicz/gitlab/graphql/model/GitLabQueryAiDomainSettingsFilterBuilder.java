package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabQueryAiDomainSettingsFilterBuilder {

    private String search;

    private GitLabQueryAiDomainSettingsFilterBuilder() {}

    public static GitLabQueryAiDomainSettingsFilterBuilder builder() {
        return new GitLabQueryAiDomainSettingsFilterBuilder();
    }

    public static GitLabQueryAiDomainSettingsFilterBuilder builder(final GitLabQueryAiDomainSettingsFilter from) {
        return new GitLabQueryAiDomainSettingsFilterBuilder()
                .search(from.search());
    }

    public GitLabQueryAiDomainSettingsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabQueryAiDomainSettingsFilter build() {
        return new GitLabQueryAiDomainSettingsFilter(search);
    }
}
