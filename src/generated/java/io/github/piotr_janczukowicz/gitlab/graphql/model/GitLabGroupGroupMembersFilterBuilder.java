package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupGroupMembersFilterBuilder {

    private String search;
    private GitLabMemberSort sort;
    private List<GitLabGroupMemberRelation> relations;
    private List<GitLabAccessLevelEnum> accessLevels;
    private Boolean enterprise;
    private List<String> ids;

    private GitLabGroupGroupMembersFilterBuilder() {}

    public static GitLabGroupGroupMembersFilterBuilder builder() {
        return new GitLabGroupGroupMembersFilterBuilder();
    }

    public static GitLabGroupGroupMembersFilterBuilder builder(final GitLabGroupGroupMembersFilter from) {
        return new GitLabGroupGroupMembersFilterBuilder()
                .search(from.search())
                .sort(from.sort())
                .relations(from.relations())
                .accessLevels(from.accessLevels())
                .enterprise(from.enterprise())
                .ids(from.ids());
    }

    public GitLabGroupGroupMembersFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabGroupGroupMembersFilterBuilder sort(final GitLabMemberSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupGroupMembersFilterBuilder relations(final List<GitLabGroupMemberRelation> relations) {
        this.relations = relations;
        return this;
    }

    public GitLabGroupGroupMembersFilterBuilder accessLevels(final List<GitLabAccessLevelEnum> accessLevels) {
        this.accessLevels = accessLevels;
        return this;
    }

    public GitLabGroupGroupMembersFilterBuilder enterprise(final Boolean enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitLabGroupGroupMembersFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabGroupGroupMembersFilter build() {
        return new GitLabGroupGroupMembersFilter(search, sort, relations, accessLevels, enterprise, ids);
    }
}
