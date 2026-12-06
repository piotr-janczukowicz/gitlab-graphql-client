package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabInstanceGoogleCloudLoggingConfigurationTypeSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

@Deprecated
final class GitLabInstanceGoogleCloudLoggingConfigurationTypeSelectorImpl
        implements GitLabInstanceGoogleCloudLoggingConfigurationTypeSelector {

    private final Cursor cursor;

    GitLabInstanceGoogleCloudLoggingConfigurationTypeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean active() {
        return cursor.requiredScalar("active", LeafType.BOOLEAN);
    }

    @Override
    public String clientEmail() {
        return cursor.requiredScalar("clientEmail", LeafType.STRING);
    }

    @Override
    public String googleProjectIdName() {
        return cursor.requiredScalar("googleProjectIdName", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String logIdName() {
        return cursor.requiredScalar("logIdName", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }
}
