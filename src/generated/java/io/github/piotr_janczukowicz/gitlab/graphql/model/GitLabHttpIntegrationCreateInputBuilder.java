package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabHttpIntegrationCreateInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String name;
    private GitLabAlertManagementIntegrationType type;
    private Boolean active;
    private String payloadExample;
    private List<GitLabAlertManagementPayloadAlertFieldInput> payloadAttributeMappings;

    private GitLabHttpIntegrationCreateInputBuilder() {}

    public static GitLabHttpIntegrationCreateInputBuilder builder() {
        return new GitLabHttpIntegrationCreateInputBuilder();
    }

    public static GitLabHttpIntegrationCreateInputBuilder builder(final GitLabHttpIntegrationCreateInput from) {
        return new GitLabHttpIntegrationCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .name(from.name())
                .type(from.type())
                .active(from.active())
                .payloadExample(from.payloadExample())
                .payloadAttributeMappings(from.payloadAttributeMappings());
    }

    public GitLabHttpIntegrationCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabHttpIntegrationCreateInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabHttpIntegrationCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabHttpIntegrationCreateInputBuilder type(final GitLabAlertManagementIntegrationType type) {
        this.type = type;
        return this;
    }

    public GitLabHttpIntegrationCreateInputBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabHttpIntegrationCreateInputBuilder payloadExample(final String payloadExample) {
        this.payloadExample = payloadExample;
        return this;
    }

    public GitLabHttpIntegrationCreateInputBuilder payloadAttributeMappings(final List<GitLabAlertManagementPayloadAlertFieldInput> payloadAttributeMappings) {
        this.payloadAttributeMappings = payloadAttributeMappings;
        return this;
    }

    public GitLabHttpIntegrationCreateInput build() {
        return new GitLabHttpIntegrationCreateInput(clientMutationId, projectPath, name, type, active, payloadExample, payloadAttributeMappings);
    }
}
