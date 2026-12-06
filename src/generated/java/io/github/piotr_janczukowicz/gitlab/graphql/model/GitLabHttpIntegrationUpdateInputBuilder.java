package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabHttpIntegrationUpdateInputBuilder {

    private String clientMutationId;
    private String id;
    private String name;
    private Boolean active;
    private String payloadExample;
    private List<GitLabAlertManagementPayloadAlertFieldInput> payloadAttributeMappings;

    private GitLabHttpIntegrationUpdateInputBuilder() {}

    public static GitLabHttpIntegrationUpdateInputBuilder builder() {
        return new GitLabHttpIntegrationUpdateInputBuilder();
    }

    public static GitLabHttpIntegrationUpdateInputBuilder builder(final GitLabHttpIntegrationUpdateInput from) {
        return new GitLabHttpIntegrationUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .name(from.name())
                .active(from.active())
                .payloadExample(from.payloadExample())
                .payloadAttributeMappings(from.payloadAttributeMappings());
    }

    public GitLabHttpIntegrationUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabHttpIntegrationUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabHttpIntegrationUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabHttpIntegrationUpdateInputBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabHttpIntegrationUpdateInputBuilder payloadExample(final String payloadExample) {
        this.payloadExample = payloadExample;
        return this;
    }

    public GitLabHttpIntegrationUpdateInputBuilder payloadAttributeMappings(final List<GitLabAlertManagementPayloadAlertFieldInput> payloadAttributeMappings) {
        this.payloadAttributeMappings = payloadAttributeMappings;
        return this;
    }

    public GitLabHttpIntegrationUpdateInput build() {
        return new GitLabHttpIntegrationUpdateInput(clientMutationId, id, name, active, payloadExample, payloadAttributeMappings);
    }
}
