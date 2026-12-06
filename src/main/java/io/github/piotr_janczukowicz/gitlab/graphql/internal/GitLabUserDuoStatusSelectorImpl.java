package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFlowTriggerEventType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserDuoStatusSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import org.jspecify.annotations.Nullable;

final class GitLabUserDuoStatusSelectorImpl implements GitLabUserDuoStatusSelector {

    private final Cursor cursor;

    GitLabUserDuoStatusSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean disabled() {
        return cursor.requiredScalar("disabled", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String disabledReason() {
        return cursor.scalar("disabledReason", LeafType.STRING);
    }

    @Override
    public List<GitLabAiFlowTriggerEventType> flowTriggerEvents() {
        return cursor.requiredScalarList(
                "flowTriggerEvents",
                LeafType.ofEnum(GitLabAiFlowTriggerEventType::of, GitLabAiFlowTriggerEventType.MENTION));
    }
}
