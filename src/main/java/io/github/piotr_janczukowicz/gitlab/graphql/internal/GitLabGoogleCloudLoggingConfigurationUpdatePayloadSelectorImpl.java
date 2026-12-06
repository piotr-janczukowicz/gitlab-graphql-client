package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGoogleCloudLoggingConfigurationTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGoogleCloudLoggingConfigurationUpdatePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
final class GitLabGoogleCloudLoggingConfigurationUpdatePayloadSelectorImpl
        implements GitLabGoogleCloudLoggingConfigurationUpdatePayloadSelector {

    private final Cursor cursor;

    GitLabGoogleCloudLoggingConfigurationUpdatePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R googleCloudLoggingConfiguration(
            final Function<GitLabGoogleCloudLoggingConfigurationTypeSelector, R> selection) {
        return cursor.object(
                "googleCloudLoggingConfiguration",
                child -> selection.apply(new GitLabGoogleCloudLoggingConfigurationTypeSelectorImpl(child)));
    }
}
