package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabWorkItemDecisionCreateInputBuilder {

    private String clientMutationId;
    private String workItemId;
    private String question;
    private String title;
    private String description;
    private String discussionId;
    private String sourceLink;
    private GitLabWorkItemDecisionResolutionInput resolution;
    private List<GitLabWorkItemDecisionOptionInput> options;

    private GitLabWorkItemDecisionCreateInputBuilder() {}

    public static GitLabWorkItemDecisionCreateInputBuilder builder() {
        return new GitLabWorkItemDecisionCreateInputBuilder();
    }

    public static GitLabWorkItemDecisionCreateInputBuilder builder(final GitLabWorkItemDecisionCreateInput from) {
        return new GitLabWorkItemDecisionCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .workItemId(from.workItemId())
                .question(from.question())
                .title(from.title())
                .description(from.description())
                .discussionId(from.discussionId())
                .sourceLink(from.sourceLink())
                .resolution(from.resolution())
                .options(from.options());
    }

    public GitLabWorkItemDecisionCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabWorkItemDecisionCreateInputBuilder workItemId(final String workItemId) {
        this.workItemId = workItemId;
        return this;
    }

    public GitLabWorkItemDecisionCreateInputBuilder question(final String question) {
        this.question = question;
        return this;
    }

    public GitLabWorkItemDecisionCreateInputBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabWorkItemDecisionCreateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabWorkItemDecisionCreateInputBuilder discussionId(final String discussionId) {
        this.discussionId = discussionId;
        return this;
    }

    public GitLabWorkItemDecisionCreateInputBuilder sourceLink(final String sourceLink) {
        this.sourceLink = sourceLink;
        return this;
    }

    public GitLabWorkItemDecisionCreateInputBuilder resolution(final GitLabWorkItemDecisionResolutionInput resolution) {
        this.resolution = resolution;
        return this;
    }

    public GitLabWorkItemDecisionCreateInputBuilder options(final List<GitLabWorkItemDecisionOptionInput> options) {
        this.options = options;
        return this;
    }

    public GitLabWorkItemDecisionCreateInput build() {
        return new GitLabWorkItemDecisionCreateInput(clientMutationId, workItemId, question, title, description, discussionId, sourceLink, resolution, options);
    }
}
