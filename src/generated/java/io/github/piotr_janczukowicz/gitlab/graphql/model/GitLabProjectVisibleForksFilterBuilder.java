package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectVisibleForksFilterBuilder {

    private GitLabAccessLevelEnum minimumAccessLevel;

    private GitLabProjectVisibleForksFilterBuilder() {}

    public static GitLabProjectVisibleForksFilterBuilder builder() {
        return new GitLabProjectVisibleForksFilterBuilder();
    }

    public static GitLabProjectVisibleForksFilterBuilder builder(final GitLabProjectVisibleForksFilter from) {
        return new GitLabProjectVisibleForksFilterBuilder()
                .minimumAccessLevel(from.minimumAccessLevel());
    }

    public GitLabProjectVisibleForksFilterBuilder minimumAccessLevel(final GitLabAccessLevelEnum minimumAccessLevel) {
        this.minimumAccessLevel = minimumAccessLevel;
        return this;
    }

    public GitLabProjectVisibleForksFilter build() {
        return new GitLabProjectVisibleForksFilter(minimumAccessLevel);
    }
}
