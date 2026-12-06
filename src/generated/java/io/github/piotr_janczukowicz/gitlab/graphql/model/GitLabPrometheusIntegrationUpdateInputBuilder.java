package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabPrometheusIntegrationUpdateInputBuilder {

    private String clientMutationId;
    private String name;
    private Boolean active;
    private String payloadExample;
    private List<GitLabAlertManagementPayloadAlertFieldInput> payloadAttributeMappings;
    private String id;
    private String apiUrl;

    private GitLabPrometheusIntegrationUpdateInputBuilder() {}

    public static GitLabPrometheusIntegrationUpdateInputBuilder builder() {
        return new GitLabPrometheusIntegrationUpdateInputBuilder();
    }

    public static GitLabPrometheusIntegrationUpdateInputBuilder builder(final GitLabPrometheusIntegrationUpdateInput from) {
        return new GitLabPrometheusIntegrationUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .name(from.name())
                .active(from.active())
                .payloadExample(from.payloadExample())
                .payloadAttributeMappings(from.payloadAttributeMappings())
                .id(from.id())
                .apiUrl(from.apiUrl());
    }

    public GitLabPrometheusIntegrationUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabPrometheusIntegrationUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabPrometheusIntegrationUpdateInputBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabPrometheusIntegrationUpdateInputBuilder payloadExample(final String payloadExample) {
        this.payloadExample = payloadExample;
        return this;
    }

    public GitLabPrometheusIntegrationUpdateInputBuilder payloadAttributeMappings(final List<GitLabAlertManagementPayloadAlertFieldInput> payloadAttributeMappings) {
        this.payloadAttributeMappings = payloadAttributeMappings;
        return this;
    }

    public GitLabPrometheusIntegrationUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabPrometheusIntegrationUpdateInputBuilder apiUrl(final String apiUrl) {
        this.apiUrl = apiUrl;
        return this;
    }

    public GitLabPrometheusIntegrationUpdateInput build() {
        return new GitLabPrometheusIntegrationUpdateInput(clientMutationId, name, active, payloadExample, payloadAttributeMappings, id, apiUrl);
    }
}
