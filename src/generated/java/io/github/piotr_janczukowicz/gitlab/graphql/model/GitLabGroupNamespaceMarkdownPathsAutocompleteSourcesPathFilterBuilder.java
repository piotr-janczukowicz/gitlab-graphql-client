package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupNamespaceMarkdownPathsAutocompleteSourcesPathFilterBuilder {

    private String iid;
    private String workItemTypeId;

    private GitLabGroupNamespaceMarkdownPathsAutocompleteSourcesPathFilterBuilder() {}

    public static GitLabGroupNamespaceMarkdownPathsAutocompleteSourcesPathFilterBuilder builder() {
        return new GitLabGroupNamespaceMarkdownPathsAutocompleteSourcesPathFilterBuilder();
    }

    public static GitLabGroupNamespaceMarkdownPathsAutocompleteSourcesPathFilterBuilder builder(final GitLabGroupNamespaceMarkdownPathsAutocompleteSourcesPathFilter from) {
        return new GitLabGroupNamespaceMarkdownPathsAutocompleteSourcesPathFilterBuilder()
                .iid(from.iid())
                .workItemTypeId(from.workItemTypeId());
    }

    public GitLabGroupNamespaceMarkdownPathsAutocompleteSourcesPathFilterBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabGroupNamespaceMarkdownPathsAutocompleteSourcesPathFilterBuilder workItemTypeId(final String workItemTypeId) {
        this.workItemTypeId = workItemTypeId;
        return this;
    }

    public GitLabGroupNamespaceMarkdownPathsAutocompleteSourcesPathFilter build() {
        return new GitLabGroupNamespaceMarkdownPathsAutocompleteSourcesPathFilter(iid, workItemTypeId);
    }
}
