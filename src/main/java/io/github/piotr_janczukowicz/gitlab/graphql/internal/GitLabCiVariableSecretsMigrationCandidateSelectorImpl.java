package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiProjectVariableSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariablePotentialSecretReasonSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariableSecretsMigrationCandidateSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCiVariableSecretsMigrationCandidateSelectorImpl
        implements GitLabCiVariableSecretsMigrationCandidateSelector {

    private final Cursor cursor;

    GitLabCiVariableSecretsMigrationCandidateSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String defaultBranch() {
        return cursor.scalar("defaultBranch", LeafType.STRING);
    }

    @Override
    public List<String> jobNames() {
        return cursor.scalarList("jobNames", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> reasons(
            final Function<GitLabCiVariablePotentialSecretReasonSelector, R> selection) {
        return cursor.requiredList(
                "reasons", child -> selection.apply(new GitLabCiVariablePotentialSecretReasonSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R variable(final Function<GitLabCiProjectVariableSelector, R> selection) {
        return cursor.requiredObject(
                "variable", child -> selection.apply(new GitLabCiProjectVariableSelectorImpl(child)));
    }
}
