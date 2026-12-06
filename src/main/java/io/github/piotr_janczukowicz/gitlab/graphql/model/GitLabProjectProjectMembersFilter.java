package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitLabProjectProjectMembersFilter(
        @Nullable String search,
        @Nullable GitLabMemberSort sort,
        @Nullable List<GitLabProjectMemberRelation> relations,
        @Nullable List<GitLabAccessLevelEnum> accessLevels,
        @Nullable List<String> ids,
        @Experimental @Nullable List<GitLabUserType> userTypes) {
    public GitLabProjectProjectMembersFilter {
        relations = ListUtils.copy(relations);
        accessLevels = ListUtils.copy(accessLevels);
        ids = ListUtils.copy(ids);
        userTypes = ListUtils.copy(userTypes);
    }
}
