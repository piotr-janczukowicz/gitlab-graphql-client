package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupLabelsFilterBuilder {

    private String title;
    private String searchTerm;
    private Boolean fuzzySearch;
    private List<GitLabLabelSearchFieldList> searchIn;
    private Boolean includeAncestorGroups;
    private Boolean archived;
    private Boolean includeDescendantGroups;
    private Boolean onlyGroupLabels;

    private GitLabGroupLabelsFilterBuilder() {}

    public static GitLabGroupLabelsFilterBuilder builder() {
        return new GitLabGroupLabelsFilterBuilder();
    }

    public static GitLabGroupLabelsFilterBuilder builder(final GitLabGroupLabelsFilter from) {
        return new GitLabGroupLabelsFilterBuilder()
                .title(from.title())
                .searchTerm(from.searchTerm())
                .fuzzySearch(from.fuzzySearch())
                .searchIn(from.searchIn())
                .includeAncestorGroups(from.includeAncestorGroups())
                .archived(from.archived())
                .includeDescendantGroups(from.includeDescendantGroups())
                .onlyGroupLabels(from.onlyGroupLabels());
    }

    public GitLabGroupLabelsFilterBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabGroupLabelsFilterBuilder searchTerm(final String searchTerm) {
        this.searchTerm = searchTerm;
        return this;
    }

    public GitLabGroupLabelsFilterBuilder fuzzySearch(final Boolean fuzzySearch) {
        this.fuzzySearch = fuzzySearch;
        return this;
    }

    public GitLabGroupLabelsFilterBuilder searchIn(final List<GitLabLabelSearchFieldList> searchIn) {
        this.searchIn = searchIn;
        return this;
    }

    public GitLabGroupLabelsFilterBuilder includeAncestorGroups(final Boolean includeAncestorGroups) {
        this.includeAncestorGroups = includeAncestorGroups;
        return this;
    }

    public GitLabGroupLabelsFilterBuilder archived(final Boolean archived) {
        this.archived = archived;
        return this;
    }

    public GitLabGroupLabelsFilterBuilder includeDescendantGroups(final Boolean includeDescendantGroups) {
        this.includeDescendantGroups = includeDescendantGroups;
        return this;
    }

    public GitLabGroupLabelsFilterBuilder onlyGroupLabels(final Boolean onlyGroupLabels) {
        this.onlyGroupLabels = onlyGroupLabels;
        return this;
    }

    public GitLabGroupLabelsFilter build() {
        return new GitLabGroupLabelsFilter(title, searchTerm, fuzzySearch, searchIn, includeAncestorGroups, archived, includeDescendantGroups, onlyGroupLabels);
    }
}
