package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTerraformModuleMetadataExampleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTerraformModuleMetadataInputSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTerraformModuleMetadataOutputSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabTerraformModuleMetadataExampleSelectorImpl implements GitLabTerraformModuleMetadataExampleSelector {

    private final Cursor cursor;

    GitLabTerraformModuleMetadataExampleSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> inputs(
            final Function<GitLabTerraformModuleMetadataInputSelector, R> selection) {
        return cursor.list(
                "inputs", child -> selection.apply(new GitLabTerraformModuleMetadataInputSelectorImpl(child)));
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> outputs(
            final Function<GitLabTerraformModuleMetadataOutputSelector, R> selection) {
        return cursor.list(
                "outputs", child -> selection.apply(new GitLabTerraformModuleMetadataOutputSelectorImpl(child)));
    }

    @Override
    public @Nullable String readme() {
        return cursor.scalar("readme", LeafType.STRING);
    }

    @Override
    public @Nullable String readmeHtml() {
        return cursor.scalar("readmeHtml", LeafType.STRING);
    }
}
