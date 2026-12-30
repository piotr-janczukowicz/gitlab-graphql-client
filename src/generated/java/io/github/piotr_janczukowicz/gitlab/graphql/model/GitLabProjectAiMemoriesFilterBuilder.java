package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectAiMemoriesFilterBuilder {

    private List<String> ids;

    private GitLabProjectAiMemoriesFilterBuilder() {}

    public static GitLabProjectAiMemoriesFilterBuilder builder() {
        return new GitLabProjectAiMemoriesFilterBuilder();
    }

    public static GitLabProjectAiMemoriesFilterBuilder builder(final GitLabProjectAiMemoriesFilter from) {
        return new GitLabProjectAiMemoriesFilterBuilder()
                .ids(from.ids());
    }

    public GitLabProjectAiMemoriesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabProjectAiMemoriesFilter build() {
        return new GitLabProjectAiMemoriesFilter(ids);
    }
}
