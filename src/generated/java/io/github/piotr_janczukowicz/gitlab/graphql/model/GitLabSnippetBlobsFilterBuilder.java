package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabSnippetBlobsFilterBuilder {

    private List<String> paths;

    private GitLabSnippetBlobsFilterBuilder() {}

    public static GitLabSnippetBlobsFilterBuilder builder() {
        return new GitLabSnippetBlobsFilterBuilder();
    }

    public static GitLabSnippetBlobsFilterBuilder builder(final GitLabSnippetBlobsFilter from) {
        return new GitLabSnippetBlobsFilterBuilder()
                .paths(from.paths());
    }

    public GitLabSnippetBlobsFilterBuilder paths(final List<String> paths) {
        this.paths = paths;
        return this;
    }

    public GitLabSnippetBlobsFilter build() {
        return new GitLabSnippetBlobsFilter(paths);
    }
}
