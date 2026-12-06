package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUpdateContainerExpirationPolicyInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private Boolean enabled;
    private GitLabContainerExpirationPolicyCadenceEnum cadence;
    private GitLabContainerExpirationPolicyOlderThanEnum olderThan;
    private GitLabContainerExpirationPolicyKeepEnum keepN;
    private String nameRegex;
    private String nameRegexKeep;

    private GitLabUpdateContainerExpirationPolicyInputBuilder() {}

    public static GitLabUpdateContainerExpirationPolicyInputBuilder builder() {
        return new GitLabUpdateContainerExpirationPolicyInputBuilder();
    }

    public static GitLabUpdateContainerExpirationPolicyInputBuilder builder(final GitLabUpdateContainerExpirationPolicyInput from) {
        return new GitLabUpdateContainerExpirationPolicyInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .enabled(from.enabled())
                .cadence(from.cadence())
                .olderThan(from.olderThan())
                .keepN(from.keepN())
                .nameRegex(from.nameRegex())
                .nameRegexKeep(from.nameRegexKeep());
    }

    public GitLabUpdateContainerExpirationPolicyInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabUpdateContainerExpirationPolicyInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabUpdateContainerExpirationPolicyInputBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitLabUpdateContainerExpirationPolicyInputBuilder cadence(final GitLabContainerExpirationPolicyCadenceEnum cadence) {
        this.cadence = cadence;
        return this;
    }

    public GitLabUpdateContainerExpirationPolicyInputBuilder olderThan(final GitLabContainerExpirationPolicyOlderThanEnum olderThan) {
        this.olderThan = olderThan;
        return this;
    }

    public GitLabUpdateContainerExpirationPolicyInputBuilder keepN(final GitLabContainerExpirationPolicyKeepEnum keepN) {
        this.keepN = keepN;
        return this;
    }

    public GitLabUpdateContainerExpirationPolicyInputBuilder nameRegex(final String nameRegex) {
        this.nameRegex = nameRegex;
        return this;
    }

    public GitLabUpdateContainerExpirationPolicyInputBuilder nameRegexKeep(final String nameRegexKeep) {
        this.nameRegexKeep = nameRegexKeep;
        return this;
    }

    public GitLabUpdateContainerExpirationPolicyInput build() {
        return new GitLabUpdateContainerExpirationPolicyInput(clientMutationId, projectPath, enabled, cadence, olderThan, keepN, nameRegex, nameRegexKeep);
    }
}
