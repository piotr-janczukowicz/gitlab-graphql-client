package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabValueStreamUpdateInput(
        @Nullable String clientMutationId,
        @Nullable GitLabValueStreamSettingInput setting,
        String id,
        @Nullable String name,
        @Nullable List<GitLabUpdateValueStreamStageInput> stages) {
    public GitLabValueStreamUpdateInput {
        requireNonNull(id, "id");
        stages = ListUtils.copy(stages);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("setting", setting, GitLabValueStreamSettingInput::toVariable)
                .value("id", id)
                .value("name", name)
                .values("stages", stages, GitLabUpdateValueStreamStageInput::toVariable)
                .build();
    }
}
