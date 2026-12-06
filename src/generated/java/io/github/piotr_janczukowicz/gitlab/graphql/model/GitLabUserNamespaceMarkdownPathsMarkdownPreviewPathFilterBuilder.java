package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUserNamespaceMarkdownPathsMarkdownPreviewPathFilterBuilder {

    private String iid;

    private GitLabUserNamespaceMarkdownPathsMarkdownPreviewPathFilterBuilder() {}

    public static GitLabUserNamespaceMarkdownPathsMarkdownPreviewPathFilterBuilder builder() {
        return new GitLabUserNamespaceMarkdownPathsMarkdownPreviewPathFilterBuilder();
    }

    public static GitLabUserNamespaceMarkdownPathsMarkdownPreviewPathFilterBuilder builder(final GitLabUserNamespaceMarkdownPathsMarkdownPreviewPathFilter from) {
        return new GitLabUserNamespaceMarkdownPathsMarkdownPreviewPathFilterBuilder()
                .iid(from.iid());
    }

    public GitLabUserNamespaceMarkdownPathsMarkdownPreviewPathFilterBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabUserNamespaceMarkdownPathsMarkdownPreviewPathFilter build() {
        return new GitLabUserNamespaceMarkdownPathsMarkdownPreviewPathFilter(iid);
    }
}
