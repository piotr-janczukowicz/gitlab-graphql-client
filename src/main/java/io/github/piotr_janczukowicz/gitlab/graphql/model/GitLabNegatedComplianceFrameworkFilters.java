package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabNegatedComplianceFrameworkFilters(
        @Nullable String id, @Nullable List<String> ids) {
    public GitLabNegatedComplianceFrameworkFilters {
        ids = ListUtils.copy(ids);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder().value("id", id).value("ids", ids).build();
    }
}
