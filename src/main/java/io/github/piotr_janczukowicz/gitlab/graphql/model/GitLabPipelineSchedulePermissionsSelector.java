package io.github.piotr_janczukowicz.gitlab.graphql.model;

public interface GitLabPipelineSchedulePermissionsSelector {

    boolean adminPipelineSchedule();

    boolean playPipelineSchedule();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "15.9")
    boolean takeOwnershipPipelineSchedule();

    boolean updatePipelineSchedule();
}
