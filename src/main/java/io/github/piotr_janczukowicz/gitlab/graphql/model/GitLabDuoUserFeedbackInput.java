package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabDuoUserFeedbackInput(
        @Nullable String clientMutationId,
        String aiMessageId,
        @Nullable GitLabTrackingEventInput trackingEvent) {
    public GitLabDuoUserFeedbackInput {
        requireNonNull(aiMessageId, "aiMessageId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("aiMessageId", aiMessageId)
                .value("trackingEvent", trackingEvent, GitLabTrackingEventInput::toVariable)
                .build();
    }
}
