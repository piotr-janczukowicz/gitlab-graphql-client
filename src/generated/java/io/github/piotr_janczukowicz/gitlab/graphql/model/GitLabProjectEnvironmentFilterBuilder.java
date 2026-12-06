package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectEnvironmentFilterBuilder {

    private String name;
    private String search;
    private List<String> states;
    private String type;

    private GitLabProjectEnvironmentFilterBuilder() {}

    public static GitLabProjectEnvironmentFilterBuilder builder() {
        return new GitLabProjectEnvironmentFilterBuilder();
    }

    public static GitLabProjectEnvironmentFilterBuilder builder(final GitLabProjectEnvironmentFilter from) {
        return new GitLabProjectEnvironmentFilterBuilder()
                .name(from.name())
                .search(from.search())
                .states(from.states())
                .type(from.type());
    }

    public GitLabProjectEnvironmentFilterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectEnvironmentFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabProjectEnvironmentFilterBuilder states(final List<String> states) {
        this.states = states;
        return this;
    }

    public GitLabProjectEnvironmentFilterBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitLabProjectEnvironmentFilter build() {
        return new GitLabProjectEnvironmentFilter(name, search, states, type);
    }
}
