package io.github.piotr_janczukowicz.gitlab.graphql.model;

public interface GitLabDuoWorkflowPermissionsSelector {

    boolean deleteDuoWorkflow();

    boolean readDuoWorkflow();

    boolean restartDuoWorkflow();

    boolean resumeDuoWorkflow();

    boolean sendDuoWorkflowMessage();

    boolean updateDuoWorkflow();
}
