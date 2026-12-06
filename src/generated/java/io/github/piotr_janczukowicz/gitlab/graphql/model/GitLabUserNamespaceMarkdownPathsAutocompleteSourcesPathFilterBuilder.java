package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUserNamespaceMarkdownPathsAutocompleteSourcesPathFilterBuilder {

    private String iid;
    private String workItemTypeId;

    private GitLabUserNamespaceMarkdownPathsAutocompleteSourcesPathFilterBuilder() {}

    public static GitLabUserNamespaceMarkdownPathsAutocompleteSourcesPathFilterBuilder builder() {
        return new GitLabUserNamespaceMarkdownPathsAutocompleteSourcesPathFilterBuilder();
    }

    public static GitLabUserNamespaceMarkdownPathsAutocompleteSourcesPathFilterBuilder builder(final GitLabUserNamespaceMarkdownPathsAutocompleteSourcesPathFilter from) {
        return new GitLabUserNamespaceMarkdownPathsAutocompleteSourcesPathFilterBuilder()
                .iid(from.iid())
                .workItemTypeId(from.workItemTypeId());
    }

    public GitLabUserNamespaceMarkdownPathsAutocompleteSourcesPathFilterBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabUserNamespaceMarkdownPathsAutocompleteSourcesPathFilterBuilder workItemTypeId(final String workItemTypeId) {
        this.workItemTypeId = workItemTypeId;
        return this;
    }

    public GitLabUserNamespaceMarkdownPathsAutocompleteSourcesPathFilter build() {
        return new GitLabUserNamespaceMarkdownPathsAutocompleteSourcesPathFilter(iid, workItemTypeId);
    }
}
