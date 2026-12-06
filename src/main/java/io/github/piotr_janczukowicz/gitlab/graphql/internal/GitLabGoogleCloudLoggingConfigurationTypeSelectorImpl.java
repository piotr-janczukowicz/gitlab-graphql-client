package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGoogleCloudLoggingConfigurationTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabGoogleCloudLoggingConfigurationTypeSelectorImpl
        implements GitLabGoogleCloudLoggingConfigurationTypeSelector {

    private final Cursor cursor;

    GitLabGoogleCloudLoggingConfigurationTypeSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> R group(final Function<GitLabGroupSelector, R> selection) {
        return cursor.requiredObject("group", child -> selection.apply(new GitLabGroupSelectorImpl(child)));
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
