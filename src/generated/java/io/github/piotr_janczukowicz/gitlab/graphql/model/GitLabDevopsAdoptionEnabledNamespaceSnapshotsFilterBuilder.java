package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabDevopsAdoptionEnabledNamespaceSnapshotsFilterBuilder {

    private Instant endTimeBefore;
    private Instant endTimeAfter;

    private GitLabDevopsAdoptionEnabledNamespaceSnapshotsFilterBuilder() {}

    public static GitLabDevopsAdoptionEnabledNamespaceSnapshotsFilterBuilder builder() {
        return new GitLabDevopsAdoptionEnabledNamespaceSnapshotsFilterBuilder();
    }

    public static GitLabDevopsAdoptionEnabledNamespaceSnapshotsFilterBuilder builder(final GitLabDevopsAdoptionEnabledNamespaceSnapshotsFilter from) {
        return new GitLabDevopsAdoptionEnabledNamespaceSnapshotsFilterBuilder()
                .endTimeBefore(from.endTimeBefore())
                .endTimeAfter(from.endTimeAfter());
    }

    public GitLabDevopsAdoptionEnabledNamespaceSnapshotsFilterBuilder endTimeBefore(final Instant endTimeBefore) {
        this.endTimeBefore = endTimeBefore;
        return this;
    }

    public GitLabDevopsAdoptionEnabledNamespaceSnapshotsFilterBuilder endTimeAfter(final Instant endTimeAfter) {
        this.endTimeAfter = endTimeAfter;
        return this;
    }

    public GitLabDevopsAdoptionEnabledNamespaceSnapshotsFilter build() {
        return new GitLabDevopsAdoptionEnabledNamespaceSnapshotsFilter(endTimeBefore, endTimeAfter);
    }
}
