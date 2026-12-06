package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabVerificationStatusFilterInputBuilder {

    private GitLabRequirementStatusFilter verificationStatus;

    private GitLabVerificationStatusFilterInputBuilder() {}

    public static GitLabVerificationStatusFilterInputBuilder builder() {
        return new GitLabVerificationStatusFilterInputBuilder();
    }

    public static GitLabVerificationStatusFilterInputBuilder builder(final GitLabVerificationStatusFilterInput from) {
        return new GitLabVerificationStatusFilterInputBuilder()
                .verificationStatus(from.verificationStatus());
    }

    public GitLabVerificationStatusFilterInputBuilder verificationStatus(final GitLabRequirementStatusFilter verificationStatus) {
        this.verificationStatus = verificationStatus;
        return this;
    }

    public GitLabVerificationStatusFilterInput build() {
        return new GitLabVerificationStatusFilterInput(verificationStatus);
    }
}
