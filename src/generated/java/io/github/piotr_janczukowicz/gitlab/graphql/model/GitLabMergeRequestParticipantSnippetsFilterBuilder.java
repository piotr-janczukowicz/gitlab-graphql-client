package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabMergeRequestParticipantSnippetsFilterBuilder {

    private List<String> ids;
    private GitLabVisibilityScopesEnum visibility;
    private GitLabTypeEnum type;

    private GitLabMergeRequestParticipantSnippetsFilterBuilder() {}

    public static GitLabMergeRequestParticipantSnippetsFilterBuilder builder() {
        return new GitLabMergeRequestParticipantSnippetsFilterBuilder();
    }

    public static GitLabMergeRequestParticipantSnippetsFilterBuilder builder(final GitLabMergeRequestParticipantSnippetsFilter from) {
        return new GitLabMergeRequestParticipantSnippetsFilterBuilder()
                .ids(from.ids())
                .visibility(from.visibility())
                .type(from.type());
    }

    public GitLabMergeRequestParticipantSnippetsFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabMergeRequestParticipantSnippetsFilterBuilder visibility(final GitLabVisibilityScopesEnum visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabMergeRequestParticipantSnippetsFilterBuilder type(final GitLabTypeEnum type) {
        this.type = type;
        return this;
    }

    public GitLabMergeRequestParticipantSnippetsFilter build() {
        return new GitLabMergeRequestParticipantSnippetsFilter(ids, visibility, type);
    }
}
