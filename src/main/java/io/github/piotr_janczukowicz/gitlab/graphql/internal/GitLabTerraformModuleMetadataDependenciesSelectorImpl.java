package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTerraformModuleMetadataDependenciesSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTerraformModuleMetadataDependencySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabTerraformModuleMetadataDependenciesSelectorImpl
        implements GitLabTerraformModuleMetadataDependenciesSelector {

    private final Cursor cursor;

    GitLabTerraformModuleMetadataDependenciesSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> modules(
            final Function<GitLabTerraformModuleMetadataDependencySelector, R> selection) {
        return cursor.list(
                "modules", child -> selection.apply(new GitLabTerraformModuleMetadataDependencySelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> providers(
            final Function<GitLabTerraformModuleMetadataDependencySelector, R> selection) {
        return cursor.list(
                "providers", child -> selection.apply(new GitLabTerraformModuleMetadataDependencySelectorImpl(child)));
    }
}
