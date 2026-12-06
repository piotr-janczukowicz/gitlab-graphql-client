package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIterationCadencesFilterBuilder {

    private String id;
    private String title;
    private Integer durationInWeeks;
    private Boolean automatic;
    private Boolean active;
    private Boolean includeAncestorGroups;

    private GitLabProjectIterationCadencesFilterBuilder() {}

    public static GitLabProjectIterationCadencesFilterBuilder builder() {
        return new GitLabProjectIterationCadencesFilterBuilder();
    }

    public static GitLabProjectIterationCadencesFilterBuilder builder(final GitLabProjectIterationCadencesFilter from) {
        return new GitLabProjectIterationCadencesFilterBuilder()
                .id(from.id())
                .title(from.title())
                .durationInWeeks(from.durationInWeeks())
                .automatic(from.automatic())
                .active(from.active())
                .includeAncestorGroups(from.includeAncestorGroups());
    }

    public GitLabProjectIterationCadencesFilterBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabProjectIterationCadencesFilterBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabProjectIterationCadencesFilterBuilder durationInWeeks(final Integer durationInWeeks) {
        this.durationInWeeks = durationInWeeks;
        return this;
    }

    public GitLabProjectIterationCadencesFilterBuilder automatic(final Boolean automatic) {
        this.automatic = automatic;
        return this;
    }

    public GitLabProjectIterationCadencesFilterBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabProjectIterationCadencesFilterBuilder includeAncestorGroups(final Boolean includeAncestorGroups) {
        this.includeAncestorGroups = includeAncestorGroups;
        return this;
    }

    public GitLabProjectIterationCadencesFilter build() {
        return new GitLabProjectIterationCadencesFilter(id, title, durationInWeeks, automatic, active, includeAncestorGroups);
    }
}
