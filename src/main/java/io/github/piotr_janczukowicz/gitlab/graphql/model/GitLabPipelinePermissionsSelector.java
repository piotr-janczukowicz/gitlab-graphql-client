package io.github.piotr_janczukowicz.gitlab.graphql.model;

public interface GitLabPipelinePermissionsSelector {

    boolean adminPipeline();

    boolean cancelPipeline();

    boolean destroyPipeline();

    boolean updatePipeline();
}
