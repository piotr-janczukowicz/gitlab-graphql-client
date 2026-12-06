package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabSetGroupValidityChecksInputBuilder {

    private String clientMutationId;
    private Boolean validityChecksEnabled;
    private String namespacePath;
    private List<Integer> projectsToExclude;

    private GitLabSetGroupValidityChecksInputBuilder() {}

    public static GitLabSetGroupValidityChecksInputBuilder builder() {
        return new GitLabSetGroupValidityChecksInputBuilder();
    }

    public static GitLabSetGroupValidityChecksInputBuilder builder(final GitLabSetGroupValidityChecksInput from) {
        return new GitLabSetGroupValidityChecksInputBuilder()
                .clientMutationId(from.clientMutationId())
                .validityChecksEnabled(from.validityChecksEnabled())
                .namespacePath(from.namespacePath())
                .projectsToExclude(from.projectsToExclude());
    }

    public GitLabSetGroupValidityChecksInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSetGroupValidityChecksInputBuilder validityChecksEnabled(final Boolean validityChecksEnabled) {
        this.validityChecksEnabled = validityChecksEnabled;
        return this;
    }

    public GitLabSetGroupValidityChecksInputBuilder namespacePath(final String namespacePath) {
        this.namespacePath = namespacePath;
        return this;
    }

    public GitLabSetGroupValidityChecksInputBuilder projectsToExclude(final List<Integer> projectsToExclude) {
        this.projectsToExclude = projectsToExclude;
        return this;
    }

    public GitLabSetGroupValidityChecksInput build() {
        return new GitLabSetGroupValidityChecksInput(clientMutationId, validityChecksEnabled, namespacePath, projectsToExclude);
    }
}
