package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupHookWebhookEventFilterBuilder {

    private GitLabTimestampRange timestampRange;

    private GitLabGroupHookWebhookEventFilterBuilder() {}

    public static GitLabGroupHookWebhookEventFilterBuilder builder() {
        return new GitLabGroupHookWebhookEventFilterBuilder();
    }

    public static GitLabGroupHookWebhookEventFilterBuilder builder(final GitLabGroupHookWebhookEventFilter from) {
        return new GitLabGroupHookWebhookEventFilterBuilder()
                .timestampRange(from.timestampRange());
    }

    public GitLabGroupHookWebhookEventFilterBuilder timestampRange(final GitLabTimestampRange timestampRange) {
        this.timestampRange = timestampRange;
        return this;
    }

    public GitLabGroupHookWebhookEventFilter build() {
        return new GitLabGroupHookWebhookEventFilter(timestampRange);
    }
}
