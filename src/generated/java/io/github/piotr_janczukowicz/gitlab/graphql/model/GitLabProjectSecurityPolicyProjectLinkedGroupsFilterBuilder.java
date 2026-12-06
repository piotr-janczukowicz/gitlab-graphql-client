package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectSecurityPolicyProjectLinkedGroupsFilterBuilder {

    private List<String> ids;
    private Boolean topLevelOnly;
    private String search;

    private GitLabProjectSecurityPolicyProjectLinkedGroupsFilterBuilder() {}

    public static GitLabProjectSecurityPolicyProjectLinkedGroupsFilterBuilder builder() {
        return new GitLabProjectSecurityPolicyProjectLinkedGroupsFilterBuilder();
    }

    public static GitLabProjectSecurityPolicyProjectLinkedGroupsFilterBuilder builder(final GitLabProjectSecurityPolicyProjectLinkedGroupsFilter from) {
        return new GitLabProjectSecurityPolicyProjectLinkedGroupsFilterBuilder()
                .ids(from.ids())
                .topLevelOnly(from.topLevelOnly())
                .search(from.search());
    }

    public GitLabProjectSecurityPolicyProjectLinkedGroupsFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabProjectSecurityPolicyProjectLinkedGroupsFilterBuilder topLevelOnly(final Boolean topLevelOnly) {
        this.topLevelOnly = topLevelOnly;
        return this;
    }

    public GitLabProjectSecurityPolicyProjectLinkedGroupsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabProjectSecurityPolicyProjectLinkedGroupsFilter build() {
        return new GitLabProjectSecurityPolicyProjectLinkedGroupsFilter(ids, topLevelOnly, search);
    }
}
