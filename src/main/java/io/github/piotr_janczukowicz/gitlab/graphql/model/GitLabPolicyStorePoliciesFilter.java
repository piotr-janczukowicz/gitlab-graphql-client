package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabPolicyStorePoliciesFilter(
        @Experimental @Nullable String triggerType,
        @Experimental @Nullable List<String> ids,
        @Experimental @Nullable GitLabGovernPolicyLifecycleStateFilter lifecycleState) {
    public GitLabPolicyStorePoliciesFilter {
        ids = ListUtils.copy(ids);
    }
}
