package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabRunnerBulkPauseInput(@Nullable String clientMutationId, List<String> ids, Boolean paused) {
    public GitLabRunnerBulkPauseInput {
        ids = ListUtils.copyOf(ids, "ids");
        requireNonNull(paused, "paused");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("ids", ids)
                .value("paused", paused)
                .build();
    }
}
