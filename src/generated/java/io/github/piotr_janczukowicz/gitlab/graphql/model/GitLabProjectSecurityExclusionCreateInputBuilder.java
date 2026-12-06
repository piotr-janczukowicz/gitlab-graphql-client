package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectSecurityExclusionCreateInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private GitLabExclusionTypeEnum type;
    private GitLabExclusionScannerEnum scanner;
    private String value;
    private Boolean active;
    private String description;

    private GitLabProjectSecurityExclusionCreateInputBuilder() {}

    public static GitLabProjectSecurityExclusionCreateInputBuilder builder() {
        return new GitLabProjectSecurityExclusionCreateInputBuilder();
    }

    public static GitLabProjectSecurityExclusionCreateInputBuilder builder(final GitLabProjectSecurityExclusionCreateInput from) {
        return new GitLabProjectSecurityExclusionCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .type(from.type())
                .scanner(from.scanner())
                .value(from.value())
                .active(from.active())
                .description(from.description());
    }

    public GitLabProjectSecurityExclusionCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabProjectSecurityExclusionCreateInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabProjectSecurityExclusionCreateInputBuilder type(final GitLabExclusionTypeEnum type) {
        this.type = type;
        return this;
    }

    public GitLabProjectSecurityExclusionCreateInputBuilder scanner(final GitLabExclusionScannerEnum scanner) {
        this.scanner = scanner;
        return this;
    }

    public GitLabProjectSecurityExclusionCreateInputBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabProjectSecurityExclusionCreateInputBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabProjectSecurityExclusionCreateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectSecurityExclusionCreateInput build() {
        return new GitLabProjectSecurityExclusionCreateInput(clientMutationId, projectPath, type, scanner, value, active, description);
    }
}
