package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabSubscriptionSpendProfileMembersFilterBuilder {

    private List<String> userIds;

    private GitLabSubscriptionSpendProfileMembersFilterBuilder() {}

    public static GitLabSubscriptionSpendProfileMembersFilterBuilder builder() {
        return new GitLabSubscriptionSpendProfileMembersFilterBuilder();
    }

    public static GitLabSubscriptionSpendProfileMembersFilterBuilder builder(final GitLabSubscriptionSpendProfileMembersFilter from) {
        return new GitLabSubscriptionSpendProfileMembersFilterBuilder()
                .userIds(from.userIds());
    }

    public GitLabSubscriptionSpendProfileMembersFilterBuilder userIds(final List<String> userIds) {
        this.userIds = userIds;
        return this;
    }

    public GitLabSubscriptionSpendProfileMembersFilter build() {
        return new GitLabSubscriptionSpendProfileMembersFilter(userIds);
    }
}
