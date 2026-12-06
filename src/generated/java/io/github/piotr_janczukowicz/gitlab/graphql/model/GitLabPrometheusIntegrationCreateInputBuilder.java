package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabPrometheusIntegrationCreateInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private GitLabAlertManagementIntegrationType type;
    private Boolean active;
    private String payloadExample;
    private List<GitLabAlertManagementPayloadAlertFieldInput> payloadAttributeMappings;
    private String name;
    private String apiUrl;

    private GitLabPrometheusIntegrationCreateInputBuilder() {}

    public static GitLabPrometheusIntegrationCreateInputBuilder builder() {
        return new GitLabPrometheusIntegrationCreateInputBuilder();
    }

    public static GitLabPrometheusIntegrationCreateInputBuilder builder(final GitLabPrometheusIntegrationCreateInput from) {
        return new GitLabPrometheusIntegrationCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .type(from.type())
                .active(from.active())
                .payloadExample(from.payloadExample())
                .payloadAttributeMappings(from.payloadAttributeMappings())
                .name(from.name())
                .apiUrl(from.apiUrl());
    }

    public GitLabPrometheusIntegrationCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabPrometheusIntegrationCreateInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabPrometheusIntegrationCreateInputBuilder type(final GitLabAlertManagementIntegrationType type) {
        this.type = type;
        return this;
    }

    public GitLabPrometheusIntegrationCreateInputBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabPrometheusIntegrationCreateInputBuilder payloadExample(final String payloadExample) {
        this.payloadExample = payloadExample;
        return this;
    }

    public GitLabPrometheusIntegrationCreateInputBuilder payloadAttributeMappings(final List<GitLabAlertManagementPayloadAlertFieldInput> payloadAttributeMappings) {
        this.payloadAttributeMappings = payloadAttributeMappings;
        return this;
    }

    public GitLabPrometheusIntegrationCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabPrometheusIntegrationCreateInputBuilder apiUrl(final String apiUrl) {
        this.apiUrl = apiUrl;
        return this;
    }

    public GitLabPrometheusIntegrationCreateInput build() {
        return new GitLabPrometheusIntegrationCreateInput(clientMutationId, projectPath, type, active, payloadExample, payloadAttributeMappings, name, apiUrl);
    }
}
