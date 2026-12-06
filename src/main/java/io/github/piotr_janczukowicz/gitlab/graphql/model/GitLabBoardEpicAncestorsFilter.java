package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitLabBoardEpicAncestorsFilter(
        @Nullable GitLabTimeframe timeframe,
        @Nullable String search,
        @Nullable List<GitLabIssuableSearchableField> in,
        @Nullable String iid,
        @Nullable List<String> iids,
        @Nullable GitLabEpicState state,
        @Nullable GitLabEpicSort sort,
        @Nullable String authorUsername,
        @Nullable List<String> labelName,
        @Nullable String milestoneTitle,
        @Nullable String iidStartsWith,
        @Nullable Boolean includeAncestorGroups,
        @Nullable Boolean includeDescendantGroups,
        @Nullable Boolean confidential,
        @Nullable String myReactionEmoji,
        @Nullable GitLabSubscriptionStatus subscribed,
        @Experimental @Nullable List<GitLabWorkItemWidgetCustomFieldFilterInputType> customField,
        @Nullable Instant createdAfter,
        @Nullable Instant createdBefore,
        @Nullable Instant updatedAfter,
        @Nullable Instant updatedBefore,
        @Nullable GitLabNegatedEpicFilterInput not,
        @Nullable GitLabUnionedEpicFilterInput or,
        @Nullable Boolean topLevelHierarchyOnly) {
    public GitLabBoardEpicAncestorsFilter {
        in = ListUtils.copy(in);
        iids = ListUtils.copy(iids);
        labelName = ListUtils.copy(labelName);
        customField = ListUtils.copy(customField);
    }
}
