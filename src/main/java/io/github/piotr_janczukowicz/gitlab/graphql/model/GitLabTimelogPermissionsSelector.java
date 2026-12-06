package io.github.piotr_janczukowicz.gitlab.graphql.model;

public interface GitLabTimelogPermissionsSelector {

    boolean adminTimelog();

    boolean deleteTimelog();
}
