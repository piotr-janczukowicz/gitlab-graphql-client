package io.github.piotr_janczukowicz.gitlab.graphql.model;

public interface GitLabJobPermissionsSelector {

    boolean cancelBuild();

    boolean readBuild();

    boolean readJobArtifacts();

    boolean updateBuild();
}
