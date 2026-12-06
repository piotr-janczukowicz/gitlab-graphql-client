package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAuditEventsInstanceAmazonS3ConfigurationCreatePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabInstanceAmazonS3ConfigurationTypeSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
final class GitLabAuditEventsInstanceAmazonS3ConfigurationCreatePayloadSelectorImpl
        implements GitLabAuditEventsInstanceAmazonS3ConfigurationCreatePayloadSelector {

    private final Cursor cursor;

    GitLabAuditEventsInstanceAmazonS3ConfigurationCreatePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R instanceAmazonS3Configuration(
            final Function<GitLabInstanceAmazonS3ConfigurationTypeSelector, R> selection) {
        return cursor.object(
                "instanceAmazonS3Configuration",
                child -> selection.apply(new GitLabInstanceAmazonS3ConfigurationTypeSelectorImpl(child)));
    }
}
