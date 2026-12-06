package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTerraformModuleMetadataExampleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTerraformModuleMetadataFieldsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTerraformModuleMetadataRootSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTerraformModuleMetadataSubmoduleSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabTerraformModuleMetadataFieldsSelectorImpl implements GitLabTerraformModuleMetadataFieldsSelector {

    private final Cursor cursor;

    GitLabTerraformModuleMetadataFieldsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> examples(
            final Function<GitLabTerraformModuleMetadataExampleSelector, R> selection) {
        return cursor.list(
                "examples", child -> selection.apply(new GitLabTerraformModuleMetadataExampleSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R root(final Function<GitLabTerraformModuleMetadataRootSelector, R> selection) {
        return cursor.requiredObject(
                "root", child -> selection.apply(new GitLabTerraformModuleMetadataRootSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> submodules(
            final Function<GitLabTerraformModuleMetadataSubmoduleSelector, R> selection) {
        return cursor.list(
                "submodules", child -> selection.apply(new GitLabTerraformModuleMetadataSubmoduleSelectorImpl(child)));
    }
}
