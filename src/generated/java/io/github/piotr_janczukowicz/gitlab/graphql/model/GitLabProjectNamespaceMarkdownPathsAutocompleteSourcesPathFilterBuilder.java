package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectNamespaceMarkdownPathsAutocompleteSourcesPathFilterBuilder {

    private String iid;
    private String workItemTypeId;

    private GitLabProjectNamespaceMarkdownPathsAutocompleteSourcesPathFilterBuilder() {}

    public static GitLabProjectNamespaceMarkdownPathsAutocompleteSourcesPathFilterBuilder builder() {
        return new GitLabProjectNamespaceMarkdownPathsAutocompleteSourcesPathFilterBuilder();
    }

    public static GitLabProjectNamespaceMarkdownPathsAutocompleteSourcesPathFilterBuilder builder(final GitLabProjectNamespaceMarkdownPathsAutocompleteSourcesPathFilter from) {
        return new GitLabProjectNamespaceMarkdownPathsAutocompleteSourcesPathFilterBuilder()
                .iid(from.iid())
                .workItemTypeId(from.workItemTypeId());
    }

    public GitLabProjectNamespaceMarkdownPathsAutocompleteSourcesPathFilterBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabProjectNamespaceMarkdownPathsAutocompleteSourcesPathFilterBuilder workItemTypeId(final String workItemTypeId) {
        this.workItemTypeId = workItemTypeId;
        return this;
    }

    public GitLabProjectNamespaceMarkdownPathsAutocompleteSourcesPathFilter build() {
        return new GitLabProjectNamespaceMarkdownPathsAutocompleteSourcesPathFilter(iid, workItemTypeId);
    }
}
