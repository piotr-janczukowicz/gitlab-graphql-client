package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabSetGroupSecretPushProtectionInputBuilder {

    private String clientMutationId;
    private Boolean secretPushProtectionEnabled;
    private String namespacePath;
    private List<Integer> projectsToExclude;

    private GitLabSetGroupSecretPushProtectionInputBuilder() {}

    public static GitLabSetGroupSecretPushProtectionInputBuilder builder() {
        return new GitLabSetGroupSecretPushProtectionInputBuilder();
    }

    public static GitLabSetGroupSecretPushProtectionInputBuilder builder(final GitLabSetGroupSecretPushProtectionInput from) {
        return new GitLabSetGroupSecretPushProtectionInputBuilder()
                .clientMutationId(from.clientMutationId())
                .secretPushProtectionEnabled(from.secretPushProtectionEnabled())
                .namespacePath(from.namespacePath())
                .projectsToExclude(from.projectsToExclude());
    }

    public GitLabSetGroupSecretPushProtectionInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSetGroupSecretPushProtectionInputBuilder secretPushProtectionEnabled(final Boolean secretPushProtectionEnabled) {
        this.secretPushProtectionEnabled = secretPushProtectionEnabled;
        return this;
    }

    public GitLabSetGroupSecretPushProtectionInputBuilder namespacePath(final String namespacePath) {
        this.namespacePath = namespacePath;
        return this;
    }

    public GitLabSetGroupSecretPushProtectionInputBuilder projectsToExclude(final List<Integer> projectsToExclude) {
        this.projectsToExclude = projectsToExclude;
        return this;
    }

    public GitLabSetGroupSecretPushProtectionInput build() {
        return new GitLabSetGroupSecretPushProtectionInput(clientMutationId, secretPushProtectionEnabled, namespacePath, projectsToExclude);
    }
}
