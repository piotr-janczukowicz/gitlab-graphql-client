package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWorkItemDescriptionTemplatesFilterBuilder {

    private String name;
    private String search;

    private GitLabGroupWorkItemDescriptionTemplatesFilterBuilder() {}

    public static GitLabGroupWorkItemDescriptionTemplatesFilterBuilder builder() {
        return new GitLabGroupWorkItemDescriptionTemplatesFilterBuilder();
    }

    public static GitLabGroupWorkItemDescriptionTemplatesFilterBuilder builder(final GitLabGroupWorkItemDescriptionTemplatesFilter from) {
        return new GitLabGroupWorkItemDescriptionTemplatesFilterBuilder()
                .name(from.name())
                .search(from.search());
    }

    public GitLabGroupWorkItemDescriptionTemplatesFilterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGroupWorkItemDescriptionTemplatesFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabGroupWorkItemDescriptionTemplatesFilter build() {
        return new GitLabGroupWorkItemDescriptionTemplatesFilter(name, search);
    }
}
