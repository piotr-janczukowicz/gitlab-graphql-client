package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabNamespaceAiDomainSettingsFilterBuilder {

    private String search;

    private GitLabNamespaceAiDomainSettingsFilterBuilder() {}

    public static GitLabNamespaceAiDomainSettingsFilterBuilder builder() {
        return new GitLabNamespaceAiDomainSettingsFilterBuilder();
    }

    public static GitLabNamespaceAiDomainSettingsFilterBuilder builder(final GitLabNamespaceAiDomainSettingsFilter from) {
        return new GitLabNamespaceAiDomainSettingsFilterBuilder()
                .search(from.search());
    }

    public GitLabNamespaceAiDomainSettingsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabNamespaceAiDomainSettingsFilter build() {
        return new GitLabNamespaceAiDomainSettingsFilter(search);
    }
}
