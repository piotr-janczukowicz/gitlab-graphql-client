package io.github.piotr_janczukowicz.gitlab.graphql.model;

public interface GitLabEnvironmentPermissionsSelector {

    boolean destroyEnvironment();

    boolean stopEnvironment();

    boolean updateEnvironment();
}
