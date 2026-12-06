package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectServicesFilterBuilder {

    private Boolean active;
    private GitLabServiceType type;

    private GitLabProjectServicesFilterBuilder() {}

    public static GitLabProjectServicesFilterBuilder builder() {
        return new GitLabProjectServicesFilterBuilder();
    }

    public static GitLabProjectServicesFilterBuilder builder(final GitLabProjectServicesFilter from) {
        return new GitLabProjectServicesFilterBuilder()
                .active(from.active())
                .type(from.type());
    }

    public GitLabProjectServicesFilterBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabProjectServicesFilterBuilder type(final GitLabServiceType type) {
        this.type = type;
        return this;
    }

    public GitLabProjectServicesFilter build() {
        return new GitLabProjectServicesFilter(active, type);
    }
}
