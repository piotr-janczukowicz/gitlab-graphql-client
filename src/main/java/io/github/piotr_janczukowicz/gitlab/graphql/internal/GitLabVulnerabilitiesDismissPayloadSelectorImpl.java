package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitiesDismissPayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabVulnerabilitiesDismissPayloadSelectorImpl implements GitLabVulnerabilitiesDismissPayloadSelector {

    private final Cursor cursor;

    GitLabVulnerabilitiesDismissPayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> List<R> vulnerabilities(
            final Function<GitLabVulnerabilitySelector, R> selection) {
        return cursor.requiredList(
                "vulnerabilities", child -> selection.apply(new GitLabVulnerabilitySelectorImpl(child)));
    }
}
