package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestResourceLabelEventsFilterBuilder {

    private String labelId;

    private GitLabMergeRequestResourceLabelEventsFilterBuilder() {}

    public static GitLabMergeRequestResourceLabelEventsFilterBuilder builder() {
        return new GitLabMergeRequestResourceLabelEventsFilterBuilder();
    }

    public static GitLabMergeRequestResourceLabelEventsFilterBuilder builder(final GitLabMergeRequestResourceLabelEventsFilter from) {
        return new GitLabMergeRequestResourceLabelEventsFilterBuilder()
                .labelId(from.labelId());
    }

    public GitLabMergeRequestResourceLabelEventsFilterBuilder labelId(final String labelId) {
        this.labelId = labelId;
        return this;
    }

    public GitLabMergeRequestResourceLabelEventsFilter build() {
        return new GitLabMergeRequestResourceLabelEventsFilter(labelId);
    }
}
