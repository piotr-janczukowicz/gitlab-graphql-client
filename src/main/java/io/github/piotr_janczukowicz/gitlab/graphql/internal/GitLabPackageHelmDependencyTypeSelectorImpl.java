package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageHelmDependencyTypeSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import org.jspecify.annotations.Nullable;

final class GitLabPackageHelmDependencyTypeSelectorImpl implements GitLabPackageHelmDependencyTypeSelector {

    private final Cursor cursor;

    GitLabPackageHelmDependencyTypeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String alias() {
        return cursor.scalar("alias", LeafType.STRING);
    }

    @Override
    public @Nullable String condition() {
        return cursor.scalar("condition", LeafType.STRING);
    }

    @Override
    public @Nullable Boolean enabled() {
        return cursor.scalar("enabled", LeafType.BOOLEAN);
    }

    @Override
    public List<GitLabJson> importValues() {
        return cursor.scalarList("importValues", LeafType.ofValueUnion(GitLabJson.class, GitLabJson.of("")));
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public @Nullable String repository() {
        return cursor.scalar("repository", LeafType.STRING);
    }

    @Override
    public List<String> tags() {
        return cursor.scalarList("tags", LeafType.STRING);
    }

    @Override
    public @Nullable String version() {
        return cursor.scalar("version", LeafType.STRING);
    }
}
