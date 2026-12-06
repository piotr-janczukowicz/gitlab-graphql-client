package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabSecurityAiFlowFeedbackCreateInput(
        @Nullable String clientMutationId,
        String vulnerabilityId,
        GitLabSecurityAiFlowFeedbackSentiment sentiment,
        @Nullable List<GitLabSecurityAiFlowFeedbackReason> reasons) {
    public GitLabSecurityAiFlowFeedbackCreateInput {
        requireNonNull(vulnerabilityId, "vulnerabilityId");
        requireNonNull(sentiment, "sentiment");
        reasons = ListUtils.copy(reasons);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("vulnerabilityId", vulnerabilityId)
                .value("sentiment", sentiment, GitLabSecurityAiFlowFeedbackSentiment::value)
                .values("reasons", reasons, GitLabSecurityAiFlowFeedbackReason::value)
                .build();
    }
}
