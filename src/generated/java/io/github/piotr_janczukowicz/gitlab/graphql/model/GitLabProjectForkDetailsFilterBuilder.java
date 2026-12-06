package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectForkDetailsFilterBuilder {

    private String ref;

    private GitLabProjectForkDetailsFilterBuilder() {}

    public static GitLabProjectForkDetailsFilterBuilder builder() {
        return new GitLabProjectForkDetailsFilterBuilder();
    }

    public static GitLabProjectForkDetailsFilterBuilder builder(final GitLabProjectForkDetailsFilter from) {
        return new GitLabProjectForkDetailsFilterBuilder()
                .ref(from.ref());
    }

    public GitLabProjectForkDetailsFilterBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabProjectForkDetailsFilter build() {
        return new GitLabProjectForkDetailsFilter(ref);
    }
}
