package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAgentPlatformUserFlowCountSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAgentPlatformUserFlowCountSelectorImpl implements GitLabAgentPlatformUserFlowCountSelector {

    private final Cursor cursor;

    GitLabAgentPlatformUserFlowCountSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String flowType() {
        return cursor.requiredScalar("flowType", LeafType.STRING);
    }

    @Override
    public int sessionsCount() {
        return cursor.requiredScalar("sessionsCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R user(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("user", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }
}
