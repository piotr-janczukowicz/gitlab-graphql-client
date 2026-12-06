package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectHookWebhookEventFilterBuilder {

    private GitLabTimestampRange timestampRange;

    private GitLabProjectHookWebhookEventFilterBuilder() {}

    public static GitLabProjectHookWebhookEventFilterBuilder builder() {
        return new GitLabProjectHookWebhookEventFilterBuilder();
    }

    public static GitLabProjectHookWebhookEventFilterBuilder builder(final GitLabProjectHookWebhookEventFilter from) {
        return new GitLabProjectHookWebhookEventFilterBuilder()
                .timestampRange(from.timestampRange());
    }

    public GitLabProjectHookWebhookEventFilterBuilder timestampRange(final GitLabTimestampRange timestampRange) {
        this.timestampRange = timestampRange;
        return this;
    }

    public GitLabProjectHookWebhookEventFilter build() {
        return new GitLabProjectHookWebhookEventFilter(timestampRange);
    }
}
