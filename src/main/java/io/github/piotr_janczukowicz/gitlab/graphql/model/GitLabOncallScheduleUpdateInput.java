package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabOncallScheduleUpdateInput(
        @Nullable String clientMutationId,
        String projectPath,
        String iid,
        @Nullable String name,
        @Nullable String description,
        @Nullable String timezone) {
    public GitLabOncallScheduleUpdateInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(iid, "iid");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("iid", iid)
                .value("name", name)
                .value("description", description)
                .value("timezone", timezone)
                .build();
    }
}
