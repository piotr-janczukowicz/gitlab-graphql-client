package io.github.piotr_janczukowicz.gitlab.graphql.model;

public interface GitLabGroupSecretsManagerPermissionsSelector {

    boolean createSecrets();

    boolean deleteSecrets();

    boolean readMetadata();

    boolean updateSecrets();
}
