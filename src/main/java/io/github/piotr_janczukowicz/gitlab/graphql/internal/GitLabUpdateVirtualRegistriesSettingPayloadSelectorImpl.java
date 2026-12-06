package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUpdateVirtualRegistriesSettingPayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVirtualRegistriesSettingSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabUpdateVirtualRegistriesSettingPayloadSelectorImpl
        implements GitLabUpdateVirtualRegistriesSettingPayloadSelector {

    private final Cursor cursor;

    GitLabUpdateVirtualRegistriesSettingPayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R virtualRegistriesSetting(
            final Function<GitLabVirtualRegistriesSettingSelector, R> selection) {
        return cursor.object(
                "virtualRegistriesSetting",
                child -> selection.apply(new GitLabVirtualRegistriesSettingSelectorImpl(child)));
    }
}
