package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabPolicyStorePoliciesFilterBuilder {

    private String triggerType;
    private List<Integer> ids;

    private GitLabPolicyStorePoliciesFilterBuilder() {}

    public static GitLabPolicyStorePoliciesFilterBuilder builder() {
        return new GitLabPolicyStorePoliciesFilterBuilder();
    }

    public static GitLabPolicyStorePoliciesFilterBuilder builder(final GitLabPolicyStorePoliciesFilter from) {
        return new GitLabPolicyStorePoliciesFilterBuilder()
                .triggerType(from.triggerType())
                .ids(from.ids());
    }

    public GitLabPolicyStorePoliciesFilterBuilder triggerType(final String triggerType) {
        this.triggerType = triggerType;
        return this;
    }

    public GitLabPolicyStorePoliciesFilterBuilder ids(final List<Integer> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabPolicyStorePoliciesFilter build() {
        return new GitLabPolicyStorePoliciesFilter(triggerType, ids);
    }
}
