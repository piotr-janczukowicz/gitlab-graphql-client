package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectEnvironmentsFilterBuilder {

    private String name;
    private String search;
    private List<String> states;
    private String type;

    private GitLabProjectEnvironmentsFilterBuilder() {}

    public static GitLabProjectEnvironmentsFilterBuilder builder() {
        return new GitLabProjectEnvironmentsFilterBuilder();
    }

    public static GitLabProjectEnvironmentsFilterBuilder builder(final GitLabProjectEnvironmentsFilter from) {
        return new GitLabProjectEnvironmentsFilterBuilder()
                .name(from.name())
                .search(from.search())
                .states(from.states())
                .type(from.type());
    }

    public GitLabProjectEnvironmentsFilterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectEnvironmentsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabProjectEnvironmentsFilterBuilder states(final List<String> states) {
        this.states = states;
        return this;
    }

    public GitLabProjectEnvironmentsFilterBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitLabProjectEnvironmentsFilter build() {
        return new GitLabProjectEnvironmentsFilter(name, search, states, type);
    }
}
