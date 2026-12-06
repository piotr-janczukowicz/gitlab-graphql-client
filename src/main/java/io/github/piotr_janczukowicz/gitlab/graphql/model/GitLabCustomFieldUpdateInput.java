package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabCustomFieldUpdateInput(
        @Nullable String clientMutationId,
        String id,
        @Nullable String name,
        @Nullable List<GitLabCustomFieldSelectOptionInput> selectOptions,
        @Nullable List<String> workItemTypeIds) {
    public GitLabCustomFieldUpdateInput {
        requireNonNull(id, "id");
        selectOptions = ListUtils.copy(selectOptions);
        workItemTypeIds = ListUtils.copy(workItemTypeIds);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("id", id)
                .value("name", name)
                .values("selectOptions", selectOptions, GitLabCustomFieldSelectOptionInput::toVariable)
                .value("workItemTypeIds", workItemTypeIds)
                .build();
    }
}
