package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabImportSourceUserResendNotificationInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabImportSourceUserResendNotificationInputBuilder() {}

    public static GitLabImportSourceUserResendNotificationInputBuilder builder() {
        return new GitLabImportSourceUserResendNotificationInputBuilder();
    }

    public static GitLabImportSourceUserResendNotificationInputBuilder builder(final GitLabImportSourceUserResendNotificationInput from) {
        return new GitLabImportSourceUserResendNotificationInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabImportSourceUserResendNotificationInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabImportSourceUserResendNotificationInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabImportSourceUserResendNotificationInput build() {
        return new GitLabImportSourceUserResendNotificationInput(clientMutationId, id);
    }
}
