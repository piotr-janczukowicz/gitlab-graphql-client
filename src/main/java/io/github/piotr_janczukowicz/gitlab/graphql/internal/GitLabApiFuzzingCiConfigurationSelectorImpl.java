package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabApiFuzzingCiConfigurationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabApiFuzzingScanMode;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabApiFuzzingScanProfileSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabApiFuzzingCiConfigurationSelectorImpl implements GitLabApiFuzzingCiConfigurationSelector {

    private final Cursor cursor;

    GitLabApiFuzzingCiConfigurationSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public List<GitLabApiFuzzingScanMode> scanModes() {
        return cursor.scalarList(
                "scanModes", LeafType.ofEnum(GitLabApiFuzzingScanMode::of, GitLabApiFuzzingScanMode.HAR));
    }

    @Override
    public <R extends @Nullable Object> List<R> scanProfiles(
            final Function<GitLabApiFuzzingScanProfileSelector, R> selection) {
        return cursor.list(
                "scanProfiles", child -> selection.apply(new GitLabApiFuzzingScanProfileSelectorImpl(child)));
    }
}
