package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabJiraUsersMappingInputType(@Nullable Integer gitlabId, String jiraAccountId) {
    public GitLabJiraUsersMappingInputType {
        requireNonNull(jiraAccountId, "jiraAccountId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("gitlabId", gitlabId)
                .value("jiraAccountId", jiraAccountId)
                .build();
    }
}
