package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupIterationCadencesFilterBuilder {

    private String id;
    private String title;
    private Integer durationInWeeks;
    private Boolean automatic;
    private Boolean active;
    private Boolean includeAncestorGroups;

    private GitLabGroupIterationCadencesFilterBuilder() {}

    public static GitLabGroupIterationCadencesFilterBuilder builder() {
        return new GitLabGroupIterationCadencesFilterBuilder();
    }

    public static GitLabGroupIterationCadencesFilterBuilder builder(final GitLabGroupIterationCadencesFilter from) {
        return new GitLabGroupIterationCadencesFilterBuilder()
                .id(from.id())
                .title(from.title())
                .durationInWeeks(from.durationInWeeks())
                .automatic(from.automatic())
                .active(from.active())
                .includeAncestorGroups(from.includeAncestorGroups());
    }

    public GitLabGroupIterationCadencesFilterBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabGroupIterationCadencesFilterBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabGroupIterationCadencesFilterBuilder durationInWeeks(final Integer durationInWeeks) {
        this.durationInWeeks = durationInWeeks;
        return this;
    }

    public GitLabGroupIterationCadencesFilterBuilder automatic(final Boolean automatic) {
        this.automatic = automatic;
        return this;
    }

    public GitLabGroupIterationCadencesFilterBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabGroupIterationCadencesFilterBuilder includeAncestorGroups(final Boolean includeAncestorGroups) {
        this.includeAncestorGroups = includeAncestorGroups;
        return this;
    }

    public GitLabGroupIterationCadencesFilter build() {
        return new GitLabGroupIterationCadencesFilter(id, title, durationInWeeks, automatic, active, includeAncestorGroups);
    }
}
