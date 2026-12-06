package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectProjectMembersFilterBuilder {

    private String search;
    private GitLabMemberSort sort;
    private List<GitLabProjectMemberRelation> relations;
    private List<GitLabAccessLevelEnum> accessLevels;
    private List<String> ids;
    private List<GitLabUserType> userTypes;

    private GitLabProjectProjectMembersFilterBuilder() {}

    public static GitLabProjectProjectMembersFilterBuilder builder() {
        return new GitLabProjectProjectMembersFilterBuilder();
    }

    public static GitLabProjectProjectMembersFilterBuilder builder(final GitLabProjectProjectMembersFilter from) {
        return new GitLabProjectProjectMembersFilterBuilder()
                .search(from.search())
                .sort(from.sort())
                .relations(from.relations())
                .accessLevels(from.accessLevels())
                .ids(from.ids())
                .userTypes(from.userTypes());
    }

    public GitLabProjectProjectMembersFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabProjectProjectMembersFilterBuilder sort(final GitLabMemberSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectProjectMembersFilterBuilder relations(final List<GitLabProjectMemberRelation> relations) {
        this.relations = relations;
        return this;
    }

    public GitLabProjectProjectMembersFilterBuilder accessLevels(final List<GitLabAccessLevelEnum> accessLevels) {
        this.accessLevels = accessLevels;
        return this;
    }

    public GitLabProjectProjectMembersFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabProjectProjectMembersFilterBuilder userTypes(final List<GitLabUserType> userTypes) {
        this.userTypes = userTypes;
        return this;
    }

    public GitLabProjectProjectMembersFilter build() {
        return new GitLabProjectProjectMembersFilter(search, sort, relations, accessLevels, ids, userTypes);
    }
}
