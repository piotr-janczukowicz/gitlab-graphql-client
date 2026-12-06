package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabOncallUserInputType(
        String username,
        @Nullable GitLabDataVisualizationColorEnum colorPalette,
        @Nullable GitLabDataVisualizationWeightEnum colorWeight) {
    public GitLabOncallUserInputType {
        requireNonNull(username, "username");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("username", username)
                .value("colorPalette", colorPalette, GitLabDataVisualizationColorEnum::value)
                .value("colorWeight", colorWeight, GitLabDataVisualizationWeightEnum::value)
                .build();
    }
}
