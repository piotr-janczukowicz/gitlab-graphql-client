package io.github.piotr_janczukowicz.gitlab.graphql.model;

public interface GitLabRunnerPermissionsSelector {

    boolean assignRunner();

    boolean deleteRunner();

    boolean readRunner();

    boolean updateRunner();
}
