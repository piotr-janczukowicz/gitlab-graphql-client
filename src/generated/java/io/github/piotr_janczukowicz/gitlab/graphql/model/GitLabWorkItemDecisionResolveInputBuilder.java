package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabWorkItemDecisionResolveInputBuilder {

    private String clientMutationId;
    private String id;
    private String resolutionRationale;
    private List<String> selectedOptionIds;
    private String resolvingNoteId;
    private String selectedOptionContent;

    private GitLabWorkItemDecisionResolveInputBuilder() {}

    public static GitLabWorkItemDecisionResolveInputBuilder builder() {
        return new GitLabWorkItemDecisionResolveInputBuilder();
    }

    public static GitLabWorkItemDecisionResolveInputBuilder builder(final GitLabWorkItemDecisionResolveInput from) {
        return new GitLabWorkItemDecisionResolveInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .resolutionRationale(from.resolutionRationale())
                .selectedOptionIds(from.selectedOptionIds())
                .resolvingNoteId(from.resolvingNoteId())
                .selectedOptionContent(from.selectedOptionContent());
    }

    public GitLabWorkItemDecisionResolveInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabWorkItemDecisionResolveInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabWorkItemDecisionResolveInputBuilder resolutionRationale(final String resolutionRationale) {
        this.resolutionRationale = resolutionRationale;
        return this;
    }

    public GitLabWorkItemDecisionResolveInputBuilder selectedOptionIds(final List<String> selectedOptionIds) {
        this.selectedOptionIds = selectedOptionIds;
        return this;
    }

    public GitLabWorkItemDecisionResolveInputBuilder resolvingNoteId(final String resolvingNoteId) {
        this.resolvingNoteId = resolvingNoteId;
        return this;
    }

    public GitLabWorkItemDecisionResolveInputBuilder selectedOptionContent(final String selectedOptionContent) {
        this.selectedOptionContent = selectedOptionContent;
        return this;
    }

    public GitLabWorkItemDecisionResolveInput build() {
        return new GitLabWorkItemDecisionResolveInput(clientMutationId, id, resolutionRationale, selectedOptionIds, resolvingNoteId, selectedOptionContent);
    }
}
