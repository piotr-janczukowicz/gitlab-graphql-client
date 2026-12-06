package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectSecurityExclusionUpdateInputBuilder {

    private String clientMutationId;
    private String id;
    private GitLabExclusionTypeEnum type;
    private GitLabExclusionScannerEnum scanner;
    private String value;
    private Boolean active;
    private String description;

    private GitLabProjectSecurityExclusionUpdateInputBuilder() {}

    public static GitLabProjectSecurityExclusionUpdateInputBuilder builder() {
        return new GitLabProjectSecurityExclusionUpdateInputBuilder();
    }

    public static GitLabProjectSecurityExclusionUpdateInputBuilder builder(final GitLabProjectSecurityExclusionUpdateInput from) {
        return new GitLabProjectSecurityExclusionUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .type(from.type())
                .scanner(from.scanner())
                .value(from.value())
                .active(from.active())
                .description(from.description());
    }

    public GitLabProjectSecurityExclusionUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabProjectSecurityExclusionUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabProjectSecurityExclusionUpdateInputBuilder type(final GitLabExclusionTypeEnum type) {
        this.type = type;
        return this;
    }

    public GitLabProjectSecurityExclusionUpdateInputBuilder scanner(final GitLabExclusionScannerEnum scanner) {
        this.scanner = scanner;
        return this;
    }

    public GitLabProjectSecurityExclusionUpdateInputBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabProjectSecurityExclusionUpdateInputBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabProjectSecurityExclusionUpdateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectSecurityExclusionUpdateInput build() {
        return new GitLabProjectSecurityExclusionUpdateInput(clientMutationId, id, type, scanner, value, active, description);
    }
}
