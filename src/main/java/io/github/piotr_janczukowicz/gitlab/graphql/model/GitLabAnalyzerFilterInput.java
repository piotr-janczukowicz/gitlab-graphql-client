package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabAnalyzerFilterInput(GitLabAnalyzerTypeEnum analyzerType, GitLabAnalyzerStatusEnum status) {
    public GitLabAnalyzerFilterInput {
        requireNonNull(analyzerType, "analyzerType");
        requireNonNull(status, "status");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("analyzerType", analyzerType, GitLabAnalyzerTypeEnum::value)
                .value("status", status, GitLabAnalyzerStatusEnum::value)
                .build();
    }
}
