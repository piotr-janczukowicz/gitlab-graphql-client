package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAmazonS3ConfigurationTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAuditEventsAmazonS3ConfigurationCreatePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
final class GitLabAuditEventsAmazonS3ConfigurationCreatePayloadSelectorImpl
        implements GitLabAuditEventsAmazonS3ConfigurationCreatePayloadSelector {

    private final Cursor cursor;

    GitLabAuditEventsAmazonS3ConfigurationCreatePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R amazonS3Configuration(
            final Function<GitLabAmazonS3ConfigurationTypeSelector, R> selection) {
        return cursor.object(
                "amazonS3Configuration",
                child -> selection.apply(new GitLabAmazonS3ConfigurationTypeSelectorImpl(child)));
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }
}
