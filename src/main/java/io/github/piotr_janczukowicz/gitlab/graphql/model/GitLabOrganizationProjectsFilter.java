package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.LocalDate;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabOrganizationProjectsFilter(
        @Nullable Boolean membership,
        @Nullable String search,
        @Nullable Boolean searchNamespaces,
        @Nullable List<String> topics,
        @Nullable Boolean personal,
        @Nullable String sort,
        @Nullable String namespacePath,
        @Nullable List<String> ids,
        @Nullable List<String> fullPaths,
        @Nullable Boolean withIssuesEnabled,
        @Nullable Boolean withMergeRequestsEnabled,
        @Nullable GitLabProjectArchived archived,
        @Nullable GitLabAccessLevelEnum minAccessLevel,
        @Nullable String programmingLanguageName,
        @Deprecated(since = "18.8") @Nullable Boolean trending,
        @Nullable Boolean aimedForDeletion,
        @Nullable Boolean notAimedForDeletion,
        @Nullable LocalDate markedForDeletionOn,
        @Nullable Boolean active,
        @Nullable GitLabVisibilityLevelsEnum visibilityLevel,
        @Nullable Boolean lastRepositoryCheckFailed,
        @Nullable Boolean includeHidden,
        @Experimental @Nullable GitLabDuoLicensedFeature duoLicensedFeature,
        @Experimental @Nullable Boolean includeLinkedGroup) {
    public GitLabOrganizationProjectsFilter {
        topics = ListUtils.copy(topics);
        ids = ListUtils.copy(ids);
        fullPaths = ListUtils.copy(fullPaths);
    }
}
