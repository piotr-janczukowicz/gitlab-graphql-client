package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabRepositoryCodeOwnersPathFilterBuilder {

    private String ref;

    private GitLabRepositoryCodeOwnersPathFilterBuilder() {}

    public static GitLabRepositoryCodeOwnersPathFilterBuilder builder() {
        return new GitLabRepositoryCodeOwnersPathFilterBuilder();
    }

    public static GitLabRepositoryCodeOwnersPathFilterBuilder builder(final GitLabRepositoryCodeOwnersPathFilter from) {
        return new GitLabRepositoryCodeOwnersPathFilterBuilder()
                .ref(from.ref());
    }

    public GitLabRepositoryCodeOwnersPathFilterBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabRepositoryCodeOwnersPathFilter build() {
        return new GitLabRepositoryCodeOwnersPathFilter(ref);
    }
}
