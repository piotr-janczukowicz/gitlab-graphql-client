package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabCurrentUserRunnersFilter(
        @Deprecated(since = "14.8") @Nullable Boolean active,
        @Nullable Boolean paused,
        @Nullable GitLabCiRunnerStatus status,
        @Nullable GitLabCiRunnerType type,
        @Nullable List<String> tagList,
        @Nullable String search,
        @Nullable GitLabCiRunnerSort sort,
        @Nullable GitLabCiRunnerUpgradeStatus upgradeStatus,
        @Nullable String creatorId,
        @Nullable String creatorUsername,
        @Nullable String versionPrefix,
        @Experimental @Nullable String ownerFullPath,
        @Nullable String assignableToProjectPath) {
    public GitLabCurrentUserRunnersFilter {
        tagList = ListUtils.copy(tagList);
    }
}
