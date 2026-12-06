package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceSessionNoteLinkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowNoteLinkType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNoteSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAiGovernanceSessionNoteLinkSelectorImpl implements GitLabAiGovernanceSessionNoteLinkSelector {

    private final Cursor cursor;

    GitLabAiGovernanceSessionNoteLinkSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public GitLabDuoWorkflowNoteLinkType linkType() {
        return cursor.requiredScalar(
                "linkType", LeafType.ofEnum(GitLabDuoWorkflowNoteLinkType::of, GitLabDuoWorkflowNoteLinkType.CREATED));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R note(final Function<GitLabNoteSelector, R> selection) {
        return cursor.object("note", child -> selection.apply(new GitLabNoteSelectorImpl(child)));
    }
}
