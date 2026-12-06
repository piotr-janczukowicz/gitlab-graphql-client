package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMarkdownPathsAutocompleteSourcesPathFilterBuilder {

    private String iid;
    private String workItemTypeId;

    private GitLabMarkdownPathsAutocompleteSourcesPathFilterBuilder() {}

    public static GitLabMarkdownPathsAutocompleteSourcesPathFilterBuilder builder() {
        return new GitLabMarkdownPathsAutocompleteSourcesPathFilterBuilder();
    }

    public static GitLabMarkdownPathsAutocompleteSourcesPathFilterBuilder builder(final GitLabMarkdownPathsAutocompleteSourcesPathFilter from) {
        return new GitLabMarkdownPathsAutocompleteSourcesPathFilterBuilder()
                .iid(from.iid())
                .workItemTypeId(from.workItemTypeId());
    }

    public GitLabMarkdownPathsAutocompleteSourcesPathFilterBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabMarkdownPathsAutocompleteSourcesPathFilterBuilder workItemTypeId(final String workItemTypeId) {
        this.workItemTypeId = workItemTypeId;
        return this;
    }

    public GitLabMarkdownPathsAutocompleteSourcesPathFilter build() {
        return new GitLabMarkdownPathsAutocompleteSourcesPathFilter(iid, workItemTypeId);
    }
}
