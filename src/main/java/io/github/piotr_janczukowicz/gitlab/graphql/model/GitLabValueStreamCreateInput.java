package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabValueStreamCreateInput(
        @Nullable String clientMutationId,
        @Nullable GitLabValueStreamSettingInput setting,
        String name,
        @Nullable List<GitLabCreateValueStreamStageInput> stages,
        String namespacePath) {
    public GitLabValueStreamCreateInput {
        requireNonNull(name, "name");
        stages = ListUtils.copy(stages);
        requireNonNull(namespacePath, "namespacePath");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("setting", setting, GitLabValueStreamSettingInput::toVariable)
                .value("name", name)
                .values("stages", stages, GitLabCreateValueStreamStageInput::toVariable)
                .value("namespacePath", namespacePath)
                .build();
    }
}
