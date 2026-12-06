package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupHookWebhookEventsFilterBuilder {

    private GitLabTimestampRange timestampRange;

    private GitLabGroupHookWebhookEventsFilterBuilder() {}

    public static GitLabGroupHookWebhookEventsFilterBuilder builder() {
        return new GitLabGroupHookWebhookEventsFilterBuilder();
    }

    public static GitLabGroupHookWebhookEventsFilterBuilder builder(final GitLabGroupHookWebhookEventsFilter from) {
        return new GitLabGroupHookWebhookEventsFilterBuilder()
                .timestampRange(from.timestampRange());
    }

    public GitLabGroupHookWebhookEventsFilterBuilder timestampRange(final GitLabTimestampRange timestampRange) {
        this.timestampRange = timestampRange;
        return this;
    }

    public GitLabGroupHookWebhookEventsFilter build() {
        return new GitLabGroupHookWebhookEventsFilter(timestampRange);
    }
}
