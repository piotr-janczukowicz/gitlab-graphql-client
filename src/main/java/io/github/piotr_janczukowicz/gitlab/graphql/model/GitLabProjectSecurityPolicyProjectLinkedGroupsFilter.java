package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitLabProjectSecurityPolicyProjectLinkedGroupsFilter(
        @Nullable List<String> ids,
        @Nullable Boolean topLevelOnly,
        @Nullable String search) {
    public GitLabProjectSecurityPolicyProjectLinkedGroupsFilter {
        ids = ListUtils.copy(ids);
    }
}
