package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitLabGroupGroupMembersFilter(
        @Nullable String search,
        @Nullable GitLabMemberSort sort,
        @Nullable List<GitLabGroupMemberRelation> relations,
        @Nullable List<GitLabAccessLevelEnum> accessLevels,
        @Nullable Boolean enterprise,
        @Nullable List<String> ids) {
    public GitLabGroupGroupMembersFilter {
        relations = ListUtils.copy(relations);
        accessLevels = ListUtils.copy(accessLevels);
        ids = ListUtils.copy(ids);
    }
}
