package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectPipelineSchedulesFilterBuilder {

    private GitLabPipelineScheduleStatus status;
    private List<String> ids;
    private GitLabPipelineScheduleSort sort;

    private GitLabProjectPipelineSchedulesFilterBuilder() {}

    public static GitLabProjectPipelineSchedulesFilterBuilder builder() {
        return new GitLabProjectPipelineSchedulesFilterBuilder();
    }

    public static GitLabProjectPipelineSchedulesFilterBuilder builder(final GitLabProjectPipelineSchedulesFilter from) {
        return new GitLabProjectPipelineSchedulesFilterBuilder()
                .status(from.status())
                .ids(from.ids())
                .sort(from.sort());
    }

    public GitLabProjectPipelineSchedulesFilterBuilder status(final GitLabPipelineScheduleStatus status) {
        this.status = status;
        return this;
    }

    public GitLabProjectPipelineSchedulesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabProjectPipelineSchedulesFilterBuilder sort(final GitLabPipelineScheduleSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectPipelineSchedulesFilter build() {
        return new GitLabProjectPipelineSchedulesFilter(status, ids, sort);
    }
}
