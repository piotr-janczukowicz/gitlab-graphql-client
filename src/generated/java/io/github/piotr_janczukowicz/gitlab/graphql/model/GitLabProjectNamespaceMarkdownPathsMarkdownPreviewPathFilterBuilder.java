package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectNamespaceMarkdownPathsMarkdownPreviewPathFilterBuilder {

    private String iid;

    private GitLabProjectNamespaceMarkdownPathsMarkdownPreviewPathFilterBuilder() {}

    public static GitLabProjectNamespaceMarkdownPathsMarkdownPreviewPathFilterBuilder builder() {
        return new GitLabProjectNamespaceMarkdownPathsMarkdownPreviewPathFilterBuilder();
    }

    public static GitLabProjectNamespaceMarkdownPathsMarkdownPreviewPathFilterBuilder builder(final GitLabProjectNamespaceMarkdownPathsMarkdownPreviewPathFilter from) {
        return new GitLabProjectNamespaceMarkdownPathsMarkdownPreviewPathFilterBuilder()
                .iid(from.iid());
    }

    public GitLabProjectNamespaceMarkdownPathsMarkdownPreviewPathFilterBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabProjectNamespaceMarkdownPathsMarkdownPreviewPathFilter build() {
        return new GitLabProjectNamespaceMarkdownPathsMarkdownPreviewPathFilter(iid);
    }
}
