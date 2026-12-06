package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabVerificationStatusInputBuilder {

    private GitLabTestReportState verificationStatus;

    private GitLabVerificationStatusInputBuilder() {}

    public static GitLabVerificationStatusInputBuilder builder() {
        return new GitLabVerificationStatusInputBuilder();
    }

    public static GitLabVerificationStatusInputBuilder builder(final GitLabVerificationStatusInput from) {
        return new GitLabVerificationStatusInputBuilder()
                .verificationStatus(from.verificationStatus());
    }

    public GitLabVerificationStatusInputBuilder verificationStatus(final GitLabTestReportState verificationStatus) {
        this.verificationStatus = verificationStatus;
        return this;
    }

    public GitLabVerificationStatusInput build() {
        return new GitLabVerificationStatusInput(verificationStatus);
    }
}
