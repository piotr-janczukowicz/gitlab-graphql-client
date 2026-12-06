package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSetSecretPushProtectionInputBuilder {

    private String clientMutationId;
    private String namespacePath;
    private Boolean enable;

    private GitLabSetSecretPushProtectionInputBuilder() {}

    public static GitLabSetSecretPushProtectionInputBuilder builder() {
        return new GitLabSetSecretPushProtectionInputBuilder();
    }

    public static GitLabSetSecretPushProtectionInputBuilder builder(final GitLabSetSecretPushProtectionInput from) {
        return new GitLabSetSecretPushProtectionInputBuilder()
                .clientMutationId(from.clientMutationId())
                .namespacePath(from.namespacePath())
                .enable(from.enable());
    }

    public GitLabSetSecretPushProtectionInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSetSecretPushProtectionInputBuilder namespacePath(final String namespacePath) {
        this.namespacePath = namespacePath;
        return this;
    }

    public GitLabSetSecretPushProtectionInputBuilder enable(final Boolean enable) {
        this.enable = enable;
        return this;
    }

    public GitLabSetSecretPushProtectionInput build() {
        return new GitLabSetSecretPushProtectionInput(clientMutationId, namespacePath, enable);
    }
}
