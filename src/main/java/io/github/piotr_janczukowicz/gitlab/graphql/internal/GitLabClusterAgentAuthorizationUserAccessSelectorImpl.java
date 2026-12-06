package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabClusterAgentAuthorizationUserAccessSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabClusterAgentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabClusterAgentAuthorizationUserAccessSelectorImpl
        implements GitLabClusterAgentAuthorizationUserAccessSelector {

    private final Cursor cursor;

    GitLabClusterAgentAuthorizationUserAccessSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R agent(final Function<GitLabClusterAgentSelector, R> selection) {
        return cursor.object("agent", child -> selection.apply(new GitLabClusterAgentSelectorImpl(child)));
    }

    @Override
    public @Nullable GitLabJson config() {
        return cursor.scalar("config", LeafType.ofValueUnion(GitLabJson.class, GitLabJson.of("")));
    }
}
