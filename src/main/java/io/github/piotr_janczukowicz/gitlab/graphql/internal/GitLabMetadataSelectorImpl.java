package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabInstanceFeatureFlagSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabKasSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMetadataSelector;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabMetadataSelectorImpl implements GitLabMetadataSelector {

    private final Cursor cursor;

    GitLabMetadataSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean enterprise() {
        return cursor.requiredScalar("enterprise", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> List<R> featureFlags(
            final List<String> names, final Function<GitLabInstanceFeatureFlagSelector, R> selection) {
        requireNonNull(names, "names");
        return cursor.requiredList(
                "featureFlags",
                child -> selection.apply(new GitLabInstanceFeatureFlagSelectorImpl(child)),
                Argument.of("names", "[String!]!", names));
    }

    @Override
    public <R extends @Nullable Object> R kas(final Function<GitLabKasSelector, R> selection) {
        return cursor.requiredObject("kas", child -> selection.apply(new GitLabKasSelectorImpl(child)));
    }

    @Override
    public @Nullable String plan() {
        return cursor.scalar("plan", LeafType.STRING);
    }

    @Override
    public String revision() {
        return cursor.requiredScalar("revision", LeafType.STRING);
    }

    @Override
    public String version() {
        return cursor.requiredScalar("version", LeafType.STRING);
    }
}
