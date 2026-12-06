package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.time.LocalDate;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabRunnersExportUsageInput(
        @Nullable String clientMutationId,
        @Nullable String fullPath,
        @Nullable GitLabCiRunnerType runnerType,
        @Nullable LocalDate fromDate,
        @Nullable LocalDate toDate,
        @Nullable Integer maxProjectCount) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("fullPath", fullPath)
                .value("runnerType", runnerType, GitLabCiRunnerType::value)
                .value("fromDate", fromDate, Object::toString)
                .value("toDate", toDate, Object::toString)
                .value("maxProjectCount", maxProjectCount)
                .build();
    }
}
