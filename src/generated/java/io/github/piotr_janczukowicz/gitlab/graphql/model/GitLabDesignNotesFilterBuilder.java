package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDesignNotesFilterBuilder {

    private GitLabNotesFilterType filter;

    private GitLabDesignNotesFilterBuilder() {}

    public static GitLabDesignNotesFilterBuilder builder() {
        return new GitLabDesignNotesFilterBuilder();
    }

    public static GitLabDesignNotesFilterBuilder builder(final GitLabDesignNotesFilter from) {
        return new GitLabDesignNotesFilterBuilder()
                .filter(from.filter());
    }

    public GitLabDesignNotesFilterBuilder filter(final GitLabNotesFilterType filter) {
        this.filter = filter;
        return this;
    }

    public GitLabDesignNotesFilter build() {
        return new GitLabDesignNotesFilter(filter);
    }
}
