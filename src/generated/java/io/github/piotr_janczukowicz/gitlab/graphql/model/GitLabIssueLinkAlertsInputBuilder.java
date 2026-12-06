package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabIssueLinkAlertsInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String iid;
    private List<String> alertReferences;

    private GitLabIssueLinkAlertsInputBuilder() {}

    public static GitLabIssueLinkAlertsInputBuilder builder() {
        return new GitLabIssueLinkAlertsInputBuilder();
    }

    public static GitLabIssueLinkAlertsInputBuilder builder(final GitLabIssueLinkAlertsInput from) {
        return new GitLabIssueLinkAlertsInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .iid(from.iid())
                .alertReferences(from.alertReferences());
    }

    public GitLabIssueLinkAlertsInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabIssueLinkAlertsInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabIssueLinkAlertsInputBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabIssueLinkAlertsInputBuilder alertReferences(final List<String> alertReferences) {
        this.alertReferences = alertReferences;
        return this;
    }

    public GitLabIssueLinkAlertsInput build() {
        return new GitLabIssueLinkAlertsInput(clientMutationId, projectPath, iid, alertReferences);
    }
}
