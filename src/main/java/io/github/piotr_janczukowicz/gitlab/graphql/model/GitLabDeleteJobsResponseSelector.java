package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabDeleteJobsResponseSelector {

    @Nullable Boolean completed();

    @Nullable Integer deletedJobs();

    @Nullable Integer queueSize();
}
