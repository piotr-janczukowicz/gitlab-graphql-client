package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectSecurityTrackedRefsFilterBuilder {

    private GitLabSecurityTrackedRefState state;

    private GitLabProjectSecurityTrackedRefsFilterBuilder() {}

    public static GitLabProjectSecurityTrackedRefsFilterBuilder builder() {
        return new GitLabProjectSecurityTrackedRefsFilterBuilder();
    }

    public static GitLabProjectSecurityTrackedRefsFilterBuilder builder(final GitLabProjectSecurityTrackedRefsFilter from) {
        return new GitLabProjectSecurityTrackedRefsFilterBuilder()
                .state(from.state());
    }

    public GitLabProjectSecurityTrackedRefsFilterBuilder state(final GitLabSecurityTrackedRefState state) {
        this.state = state;
        return this;
    }

    public GitLabProjectSecurityTrackedRefsFilter build() {
        return new GitLabProjectSecurityTrackedRefsFilter(state);
    }
}
