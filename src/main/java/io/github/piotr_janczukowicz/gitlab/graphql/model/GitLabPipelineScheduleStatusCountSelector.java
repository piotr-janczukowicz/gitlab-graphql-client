package io.github.piotr_janczukowicz.gitlab.graphql.model;

public interface GitLabPipelineScheduleStatusCountSelector {

    int active();

    int inactive();

    int total();
}
