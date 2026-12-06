package io.github.piotr_janczukowicz.gitlab.graphql.model;

public interface GitLabProjectSecretsManagerPermissionsSelector {

    boolean createSecrets();

    boolean deleteSecrets();

    boolean readMetadata();

    boolean updateSecrets();
}
