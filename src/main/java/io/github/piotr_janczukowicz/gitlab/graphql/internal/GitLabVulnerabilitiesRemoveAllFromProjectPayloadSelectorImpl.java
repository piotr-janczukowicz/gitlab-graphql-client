package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitiesRemoveAllFromProjectPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabVulnerabilitiesRemoveAllFromProjectPayloadSelectorImpl
        implements GitLabVulnerabilitiesRemoveAllFromProjectPayloadSelector {

    private final Cursor cursor;

    GitLabVulnerabilitiesRemoveAllFromProjectPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> projects(final Function<GitLabProjectSelector, R> selection) {
        return cursor.requiredList("projects", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }
}
