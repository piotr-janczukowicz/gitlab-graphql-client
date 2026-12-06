package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomSystemDashboardSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

final class GitLabCustomSystemDashboardSelectorImpl implements GitLabCustomSystemDashboardSelector {

    private final Cursor cursor;

    GitLabCustomSystemDashboardSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public GitLabJson config() {
        return cursor.requiredScalar("config", LeafType.ofValueUnion(GitLabJson.class, GitLabJson.of("")));
    }

    @Override
    public @Nullable Instant createdAt() {
        return cursor.scalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public List<String> errors() {
        return cursor.scalarList("errors", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public @Nullable String slug() {
        return cursor.scalar("slug", LeafType.STRING);
    }

    @Override
    public boolean system() {
        return cursor.requiredScalar("system", LeafType.BOOLEAN);
    }
}
