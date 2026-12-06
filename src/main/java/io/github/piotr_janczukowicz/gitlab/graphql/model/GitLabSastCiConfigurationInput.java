package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabSastCiConfigurationInput(
        @Nullable List<GitLabSastCiConfigurationEntityInput> global,
        @Nullable List<GitLabSastCiConfigurationEntityInput> pipeline,
        @Nullable List<GitLabSastCiConfigurationAnalyzersEntityInput> analyzers) {
    public GitLabSastCiConfigurationInput {
        global = ListUtils.copy(global);
        pipeline = ListUtils.copy(pipeline);
        analyzers = ListUtils.copy(analyzers);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .values("global", global, GitLabSastCiConfigurationEntityInput::toVariable)
                .values("pipeline", pipeline, GitLabSastCiConfigurationEntityInput::toVariable)
                .values("analyzers", analyzers, GitLabSastCiConfigurationAnalyzersEntityInput::toVariable)
                .build();
    }
}
