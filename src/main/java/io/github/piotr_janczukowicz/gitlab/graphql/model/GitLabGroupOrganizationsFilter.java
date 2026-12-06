package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitLabGroupOrganizationsFilter(
        @Nullable GitLabOrganizationSort sort,
        @Nullable String search,
        @Nullable GitLabCustomerRelationsOrganizationState state,
        @Nullable List<String> ids) {
    public GitLabGroupOrganizationsFilter {
        ids = ListUtils.copy(ids);
    }
}
