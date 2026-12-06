package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerableDependencySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerablePackageSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabVulnerableDependencySelectorImpl implements GitLabVulnerableDependencySelector {

    private final Cursor cursor;

    GitLabVulnerableDependencySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R packageValue(
            final Function<GitLabVulnerablePackageSelector, R> selection) {
        return cursor.object("package", child -> selection.apply(new GitLabVulnerablePackageSelectorImpl(child)));
    }

    @Override
    public @Nullable String version() {
        return cursor.scalar("version", LeafType.STRING);
    }
}
