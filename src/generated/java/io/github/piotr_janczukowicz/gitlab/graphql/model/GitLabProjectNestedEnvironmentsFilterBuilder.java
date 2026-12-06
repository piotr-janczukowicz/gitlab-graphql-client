package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectNestedEnvironmentsFilterBuilder {

    private String name;
    private String search;
    private List<String> states;
    private String type;

    private GitLabProjectNestedEnvironmentsFilterBuilder() {}

    public static GitLabProjectNestedEnvironmentsFilterBuilder builder() {
        return new GitLabProjectNestedEnvironmentsFilterBuilder();
    }

    public static GitLabProjectNestedEnvironmentsFilterBuilder builder(final GitLabProjectNestedEnvironmentsFilter from) {
        return new GitLabProjectNestedEnvironmentsFilterBuilder()
                .name(from.name())
                .search(from.search())
                .states(from.states())
                .type(from.type());
    }

    public GitLabProjectNestedEnvironmentsFilterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectNestedEnvironmentsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabProjectNestedEnvironmentsFilterBuilder states(final List<String> states) {
        this.states = states;
        return this;
    }

    public GitLabProjectNestedEnvironmentsFilterBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitLabProjectNestedEnvironmentsFilter build() {
        return new GitLabProjectNestedEnvironmentsFilter(name, search, states, type);
    }
}
