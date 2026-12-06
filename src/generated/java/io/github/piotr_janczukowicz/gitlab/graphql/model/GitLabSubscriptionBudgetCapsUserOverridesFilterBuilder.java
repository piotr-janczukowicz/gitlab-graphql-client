package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabSubscriptionBudgetCapsUserOverridesFilterBuilder {

    private List<String> userIds;

    private GitLabSubscriptionBudgetCapsUserOverridesFilterBuilder() {}

    public static GitLabSubscriptionBudgetCapsUserOverridesFilterBuilder builder() {
        return new GitLabSubscriptionBudgetCapsUserOverridesFilterBuilder();
    }

    public static GitLabSubscriptionBudgetCapsUserOverridesFilterBuilder builder(final GitLabSubscriptionBudgetCapsUserOverridesFilter from) {
        return new GitLabSubscriptionBudgetCapsUserOverridesFilterBuilder()
                .userIds(from.userIds());
    }

    public GitLabSubscriptionBudgetCapsUserOverridesFilterBuilder userIds(final List<String> userIds) {
        this.userIds = userIds;
        return this;
    }

    public GitLabSubscriptionBudgetCapsUserOverridesFilter build() {
        return new GitLabSubscriptionBudgetCapsUserOverridesFilter(userIds);
    }
}
