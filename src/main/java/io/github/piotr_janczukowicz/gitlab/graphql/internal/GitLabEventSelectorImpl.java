package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEventAction;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEventSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEventTargetTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPushEventPayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabEventSelectorImpl implements GitLabEventSelector {

    private final Cursor cursor;

    GitLabEventSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public GitLabEventAction action() {
        return cursor.requiredScalar("action", LeafType.ofEnum(GitLabEventAction::of, GitLabEventAction.CREATED));
    }

    @Override
    public <R extends @Nullable Object> R author(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.requiredObject("author", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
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
    public <R extends @Nullable Object> @Nullable R project(final Function<GitLabProjectSelector, R> selection) {
        return cursor.object("project", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R pushEventPayload(
            final Function<GitLabPushEventPayloadSelector, R> selection) {
        return cursor.object(
                "pushEventPayload", child -> selection.apply(new GitLabPushEventPayloadSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R target(final Function<GitLabEventTargetTypeSelector, R> selection) {
        return cursor.object("target", child -> selection.apply(new GitLabEventTargetTypeSelectorImpl(child)));
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }
}
