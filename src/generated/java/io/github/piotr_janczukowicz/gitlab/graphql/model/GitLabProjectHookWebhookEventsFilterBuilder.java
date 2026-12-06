package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectHookWebhookEventsFilterBuilder {

    private GitLabTimestampRange timestampRange;

    private GitLabProjectHookWebhookEventsFilterBuilder() {}

    public static GitLabProjectHookWebhookEventsFilterBuilder builder() {
        return new GitLabProjectHookWebhookEventsFilterBuilder();
    }

    public static GitLabProjectHookWebhookEventsFilterBuilder builder(final GitLabProjectHookWebhookEventsFilter from) {
        return new GitLabProjectHookWebhookEventsFilterBuilder()
                .timestampRange(from.timestampRange());
    }

    public GitLabProjectHookWebhookEventsFilterBuilder timestampRange(final GitLabTimestampRange timestampRange) {
        this.timestampRange = timestampRange;
        return this;
    }

    public GitLabProjectHookWebhookEventsFilter build() {
        return new GitLabProjectHookWebhookEventsFilter(timestampRange);
    }
}
