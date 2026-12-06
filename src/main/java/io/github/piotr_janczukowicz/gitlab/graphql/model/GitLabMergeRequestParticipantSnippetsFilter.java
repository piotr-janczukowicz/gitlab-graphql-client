package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitLabMergeRequestParticipantSnippetsFilter(
        @Nullable List<String> ids,
        @Nullable GitLabVisibilityScopesEnum visibility,
        @Nullable GitLabTypeEnum type) {
    public GitLabMergeRequestParticipantSnippetsFilter {
        ids = ListUtils.copy(ids);
    }
}
