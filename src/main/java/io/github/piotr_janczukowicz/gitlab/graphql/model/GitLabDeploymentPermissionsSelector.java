package io.github.piotr_janczukowicz.gitlab.graphql.model;

public interface GitLabDeploymentPermissionsSelector {

    boolean approveDeployment();

    boolean destroyDeployment();

    boolean updateDeployment();
}
