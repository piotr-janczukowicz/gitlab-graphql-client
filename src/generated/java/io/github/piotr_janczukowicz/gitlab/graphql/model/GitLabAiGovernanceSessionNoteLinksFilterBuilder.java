package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAiGovernanceSessionNoteLinksFilterBuilder {

    private Boolean excludeSessionEvents;

    private GitLabAiGovernanceSessionNoteLinksFilterBuilder() {}

    public static GitLabAiGovernanceSessionNoteLinksFilterBuilder builder() {
        return new GitLabAiGovernanceSessionNoteLinksFilterBuilder();
    }

    public static GitLabAiGovernanceSessionNoteLinksFilterBuilder builder(final GitLabAiGovernanceSessionNoteLinksFilter from) {
        return new GitLabAiGovernanceSessionNoteLinksFilterBuilder()
                .excludeSessionEvents(from.excludeSessionEvents());
    }

    public GitLabAiGovernanceSessionNoteLinksFilterBuilder excludeSessionEvents(final Boolean excludeSessionEvents) {
        this.excludeSessionEvents = excludeSessionEvents;
        return this;
    }

    public GitLabAiGovernanceSessionNoteLinksFilter build() {
        return new GitLabAiGovernanceSessionNoteLinksFilter(excludeSessionEvents);
    }
}
