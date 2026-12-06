package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabInstanceGoogleCloudLoggingConfigurationCreatePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabInstanceGoogleCloudLoggingConfigurationTypeSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
final class GitLabInstanceGoogleCloudLoggingConfigurationCreatePayloadSelectorImpl
        implements GitLabInstanceGoogleCloudLoggingConfigurationCreatePayloadSelector {

    private final Cursor cursor;

    GitLabInstanceGoogleCloudLoggingConfigurationCreatePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R instanceGoogleCloudLoggingConfiguration(
            final Function<GitLabInstanceGoogleCloudLoggingConfigurationTypeSelector, R> selection) {
        return cursor.object(
                "instanceGoogleCloudLoggingConfiguration",
                child -> selection.apply(new GitLabInstanceGoogleCloudLoggingConfigurationTypeSelectorImpl(child)));
    }
}
