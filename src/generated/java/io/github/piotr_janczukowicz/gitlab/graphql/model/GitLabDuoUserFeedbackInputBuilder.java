package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDuoUserFeedbackInputBuilder {

    private String clientMutationId;
    private String aiMessageId;
    private GitLabTrackingEventInput trackingEvent;

    private GitLabDuoUserFeedbackInputBuilder() {}

    public static GitLabDuoUserFeedbackInputBuilder builder() {
        return new GitLabDuoUserFeedbackInputBuilder();
    }

    public static GitLabDuoUserFeedbackInputBuilder builder(final GitLabDuoUserFeedbackInput from) {
        return new GitLabDuoUserFeedbackInputBuilder()
                .clientMutationId(from.clientMutationId())
                .aiMessageId(from.aiMessageId())
                .trackingEvent(from.trackingEvent());
    }

    public GitLabDuoUserFeedbackInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabDuoUserFeedbackInputBuilder aiMessageId(final String aiMessageId) {
        this.aiMessageId = aiMessageId;
        return this;
    }

    public GitLabDuoUserFeedbackInputBuilder trackingEvent(final GitLabTrackingEventInput trackingEvent) {
        this.trackingEvent = trackingEvent;
        return this;
    }

    public GitLabDuoUserFeedbackInput build() {
        return new GitLabDuoUserFeedbackInput(clientMutationId, aiMessageId, trackingEvent);
    }
}
