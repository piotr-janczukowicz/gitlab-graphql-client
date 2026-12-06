package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectSecurityPolicyEligibleProjectsFilterBuilder {

    private String search;
    private List<String> ids;

    private GitLabProjectSecurityPolicyEligibleProjectsFilterBuilder() {}

    public static GitLabProjectSecurityPolicyEligibleProjectsFilterBuilder builder() {
        return new GitLabProjectSecurityPolicyEligibleProjectsFilterBuilder();
    }

    public static GitLabProjectSecurityPolicyEligibleProjectsFilterBuilder builder(final GitLabProjectSecurityPolicyEligibleProjectsFilter from) {
        return new GitLabProjectSecurityPolicyEligibleProjectsFilterBuilder()
                .search(from.search())
                .ids(from.ids());
    }

    public GitLabProjectSecurityPolicyEligibleProjectsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabProjectSecurityPolicyEligibleProjectsFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabProjectSecurityPolicyEligibleProjectsFilter build() {
        return new GitLabProjectSecurityPolicyEligibleProjectsFilter(search, ids);
    }
}
