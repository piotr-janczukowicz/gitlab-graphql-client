package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectLabelsFilterBuilder {

    private String title;
    private String searchTerm;
    private Boolean fuzzySearch;
    private List<GitLabLabelSearchFieldList> searchIn;
    private Boolean includeAncestorGroups;
    private Boolean archived;

    private GitLabProjectLabelsFilterBuilder() {}

    public static GitLabProjectLabelsFilterBuilder builder() {
        return new GitLabProjectLabelsFilterBuilder();
    }

    public static GitLabProjectLabelsFilterBuilder builder(final GitLabProjectLabelsFilter from) {
        return new GitLabProjectLabelsFilterBuilder()
                .title(from.title())
                .searchTerm(from.searchTerm())
                .fuzzySearch(from.fuzzySearch())
                .searchIn(from.searchIn())
                .includeAncestorGroups(from.includeAncestorGroups())
                .archived(from.archived());
    }

    public GitLabProjectLabelsFilterBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabProjectLabelsFilterBuilder searchTerm(final String searchTerm) {
        this.searchTerm = searchTerm;
        return this;
    }

    public GitLabProjectLabelsFilterBuilder fuzzySearch(final Boolean fuzzySearch) {
        this.fuzzySearch = fuzzySearch;
        return this;
    }

    public GitLabProjectLabelsFilterBuilder searchIn(final List<GitLabLabelSearchFieldList> searchIn) {
        this.searchIn = searchIn;
        return this;
    }

    public GitLabProjectLabelsFilterBuilder includeAncestorGroups(final Boolean includeAncestorGroups) {
        this.includeAncestorGroups = includeAncestorGroups;
        return this;
    }

    public GitLabProjectLabelsFilterBuilder archived(final Boolean archived) {
        this.archived = archived;
        return this;
    }

    public GitLabProjectLabelsFilter build() {
        return new GitLabProjectLabelsFilter(title, searchTerm, fuzzySearch, searchIn, includeAncestorGroups, archived);
    }
}
