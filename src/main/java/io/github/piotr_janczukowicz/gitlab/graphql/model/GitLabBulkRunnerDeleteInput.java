package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabBulkRunnerDeleteInput(
        @Nullable String clientMutationId, @Nullable List<String> ids) {
    public GitLabBulkRunnerDeleteInput {
        ids = ListUtils.copy(ids);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("ids", ids)
                .build();
    }
}
