package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabComplianceFrameworkFilters(
        @Nullable String id,
        @Nullable List<String> ids,
        @Nullable GitLabNegatedComplianceFrameworkFilters not,
        @Nullable GitLabComplianceFrameworkPresenceFilter presenceFilter) {
    public GitLabComplianceFrameworkFilters {
        ids = ListUtils.copy(ids);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("id", id)
                .value("ids", ids)
                .value("not", not, GitLabNegatedComplianceFrameworkFilters::toVariable)
                .value("presenceFilter", presenceFilter, GitLabComplianceFrameworkPresenceFilter::value)
                .build();
    }
}
