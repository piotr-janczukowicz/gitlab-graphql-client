package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitLabVulnerabilitiesArchiveInputBuilder {

    private String clientMutationId;
    private String projectId;
    private LocalDate date;

    private GitLabVulnerabilitiesArchiveInputBuilder() {}

    public static GitLabVulnerabilitiesArchiveInputBuilder builder() {
        return new GitLabVulnerabilitiesArchiveInputBuilder();
    }

    public static GitLabVulnerabilitiesArchiveInputBuilder builder(final GitLabVulnerabilitiesArchiveInput from) {
        return new GitLabVulnerabilitiesArchiveInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectId(from.projectId())
                .date(from.date());
    }

    public GitLabVulnerabilitiesArchiveInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabVulnerabilitiesArchiveInputBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabVulnerabilitiesArchiveInputBuilder date(final LocalDate date) {
        this.date = date;
        return this;
    }

    public GitLabVulnerabilitiesArchiveInput build() {
        return new GitLabVulnerabilitiesArchiveInput(clientMutationId, projectId, date);
    }
}
