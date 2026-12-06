package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecondarySecurityFeatureSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityFeatureSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabSecurityFeatureSelectorImpl implements GitLabSecurityFeatureSelector {

    private final Cursor cursor;

    GitLabSecurityFeatureSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String anchor() {
        return cursor.scalar("anchor", LeafType.STRING);
    }

    @Override
    public @Nullable String configurationHelpPath() {
        return cursor.scalar("configurationHelpPath", LeafType.STRING);
    }

    @Override
    public String description() {
        return cursor.requiredScalar("description", LeafType.STRING);
    }

    @Override
    public String helpPath() {
        return cursor.requiredScalar("helpPath", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R secondary(
            final Function<GitLabSecondarySecurityFeatureSelector, R> selection) {
        return cursor.object(
                "secondary", child -> selection.apply(new GitLabSecondarySecurityFeatureSelectorImpl(child)));
    }

    @Override
    public @Nullable String shortName() {
        return cursor.scalar("shortName", LeafType.STRING);
    }

    @Override
    public String type() {
        return cursor.requiredScalar("type", LeafType.STRING);
    }
}
