package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabWorkItemDecisionUpdateInputBuilder {

    private String clientMutationId;
    private String id;
    private String question;
    private String title;
    private String description;
    private String resolutionRationale;
    private String resolvedById;
    private String resolvingNoteId;
    private String discussionId;
    private String sourceLink;
    private List<GitLabWorkItemDecisionOptionUpdateInput> options;
    private String selectedOptionContent;

    private GitLabWorkItemDecisionUpdateInputBuilder() {}

    public static GitLabWorkItemDecisionUpdateInputBuilder builder() {
        return new GitLabWorkItemDecisionUpdateInputBuilder();
    }

    public static GitLabWorkItemDecisionUpdateInputBuilder builder(final GitLabWorkItemDecisionUpdateInput from) {
        return new GitLabWorkItemDecisionUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .question(from.question())
                .title(from.title())
                .description(from.description())
                .resolutionRationale(from.resolutionRationale())
                .resolvedById(from.resolvedById())
                .resolvingNoteId(from.resolvingNoteId())
                .discussionId(from.discussionId())
                .sourceLink(from.sourceLink())
                .options(from.options())
                .selectedOptionContent(from.selectedOptionContent());
    }

    public GitLabWorkItemDecisionUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabWorkItemDecisionUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabWorkItemDecisionUpdateInputBuilder question(final String question) {
        this.question = question;
        return this;
    }

    public GitLabWorkItemDecisionUpdateInputBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabWorkItemDecisionUpdateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabWorkItemDecisionUpdateInputBuilder resolutionRationale(final String resolutionRationale) {
        this.resolutionRationale = resolutionRationale;
        return this;
    }

    public GitLabWorkItemDecisionUpdateInputBuilder resolvedById(final String resolvedById) {
        this.resolvedById = resolvedById;
        return this;
    }

    public GitLabWorkItemDecisionUpdateInputBuilder resolvingNoteId(final String resolvingNoteId) {
        this.resolvingNoteId = resolvingNoteId;
        return this;
    }

    public GitLabWorkItemDecisionUpdateInputBuilder discussionId(final String discussionId) {
        this.discussionId = discussionId;
        return this;
    }

    public GitLabWorkItemDecisionUpdateInputBuilder sourceLink(final String sourceLink) {
        this.sourceLink = sourceLink;
        return this;
    }

    public GitLabWorkItemDecisionUpdateInputBuilder options(final List<GitLabWorkItemDecisionOptionUpdateInput> options) {
        this.options = options;
        return this;
    }

    public GitLabWorkItemDecisionUpdateInputBuilder selectedOptionContent(final String selectedOptionContent) {
        this.selectedOptionContent = selectedOptionContent;
        return this;
    }

    public GitLabWorkItemDecisionUpdateInput build() {
        return new GitLabWorkItemDecisionUpdateInput(clientMutationId, id, question, title, description, resolutionRationale, resolvedById, resolvingNoteId, discussionId, sourceLink, options, selectedOptionContent);
    }
}
