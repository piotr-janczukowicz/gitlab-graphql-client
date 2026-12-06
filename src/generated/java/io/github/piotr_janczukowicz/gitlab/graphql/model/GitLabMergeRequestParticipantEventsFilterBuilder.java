package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestParticipantEventsFilterBuilder {

    private GitLabUserEventFilter filter;

    private GitLabMergeRequestParticipantEventsFilterBuilder() {}

    public static GitLabMergeRequestParticipantEventsFilterBuilder builder() {
        return new GitLabMergeRequestParticipantEventsFilterBuilder();
    }

    public static GitLabMergeRequestParticipantEventsFilterBuilder builder(final GitLabMergeRequestParticipantEventsFilter from) {
        return new GitLabMergeRequestParticipantEventsFilterBuilder()
                .filter(from.filter());
    }

    public GitLabMergeRequestParticipantEventsFilterBuilder filter(final GitLabUserEventFilter filter) {
        this.filter = filter;
        return this;
    }

    public GitLabMergeRequestParticipantEventsFilter build() {
        return new GitLabMergeRequestParticipantEventsFilter(filter);
    }
}
