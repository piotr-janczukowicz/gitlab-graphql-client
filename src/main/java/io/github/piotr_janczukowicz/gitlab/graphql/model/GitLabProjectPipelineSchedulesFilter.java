package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitLabProjectPipelineSchedulesFilter(
        @Nullable GitLabPipelineScheduleStatus status,
        @Nullable List<String> ids,
        @Nullable GitLabPipelineScheduleSort sort) {
    public GitLabProjectPipelineSchedulesFilter {
        ids = ListUtils.copy(ids);
    }
}
