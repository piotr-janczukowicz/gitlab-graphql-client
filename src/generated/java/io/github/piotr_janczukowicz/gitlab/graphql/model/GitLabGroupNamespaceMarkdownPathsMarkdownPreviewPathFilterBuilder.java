package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupNamespaceMarkdownPathsMarkdownPreviewPathFilterBuilder {

    private String iid;

    private GitLabGroupNamespaceMarkdownPathsMarkdownPreviewPathFilterBuilder() {}

    public static GitLabGroupNamespaceMarkdownPathsMarkdownPreviewPathFilterBuilder builder() {
        return new GitLabGroupNamespaceMarkdownPathsMarkdownPreviewPathFilterBuilder();
    }

    public static GitLabGroupNamespaceMarkdownPathsMarkdownPreviewPathFilterBuilder builder(final GitLabGroupNamespaceMarkdownPathsMarkdownPreviewPathFilter from) {
        return new GitLabGroupNamespaceMarkdownPathsMarkdownPreviewPathFilterBuilder()
                .iid(from.iid());
    }

    public GitLabGroupNamespaceMarkdownPathsMarkdownPreviewPathFilterBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabGroupNamespaceMarkdownPathsMarkdownPreviewPathFilter build() {
        return new GitLabGroupNamespaceMarkdownPathsMarkdownPreviewPathFilter(iid);
    }
}
