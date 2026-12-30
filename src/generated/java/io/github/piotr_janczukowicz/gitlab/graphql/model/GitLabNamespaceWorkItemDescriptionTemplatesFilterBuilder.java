package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabNamespaceWorkItemDescriptionTemplatesFilterBuilder {

    private String name;
    private String search;
    private String nameSearch;

    private GitLabNamespaceWorkItemDescriptionTemplatesFilterBuilder() {}

    public static GitLabNamespaceWorkItemDescriptionTemplatesFilterBuilder builder() {
        return new GitLabNamespaceWorkItemDescriptionTemplatesFilterBuilder();
    }

    public static GitLabNamespaceWorkItemDescriptionTemplatesFilterBuilder builder(final GitLabNamespaceWorkItemDescriptionTemplatesFilter from) {
        return new GitLabNamespaceWorkItemDescriptionTemplatesFilterBuilder()
                .name(from.name())
                .search(from.search())
                .nameSearch(from.nameSearch());
    }

    public GitLabNamespaceWorkItemDescriptionTemplatesFilterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabNamespaceWorkItemDescriptionTemplatesFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabNamespaceWorkItemDescriptionTemplatesFilterBuilder nameSearch(final String nameSearch) {
        this.nameSearch = nameSearch;
        return this;
    }

    public GitLabNamespaceWorkItemDescriptionTemplatesFilter build() {
        return new GitLabNamespaceWorkItemDescriptionTemplatesFilter(name, search, nameSearch);
    }
}
