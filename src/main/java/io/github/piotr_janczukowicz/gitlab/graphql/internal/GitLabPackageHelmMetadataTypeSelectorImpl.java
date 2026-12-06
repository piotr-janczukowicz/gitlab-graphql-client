package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageHelmDependencyTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageHelmMaintainerTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageHelmMetadataTypeSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabPackageHelmMetadataTypeSelectorImpl implements GitLabPackageHelmMetadataTypeSelector {

    private final Cursor cursor;

    GitLabPackageHelmMetadataTypeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable GitLabJson annotations() {
        return cursor.scalar("annotations", LeafType.ofValueUnion(GitLabJson.class, GitLabJson.of("")));
    }

    @Override
    public String apiVersion() {
        return cursor.requiredScalar("apiVersion", LeafType.STRING);
    }

    @Override
    public @Nullable String appVersion() {
        return cursor.scalar("appVersion", LeafType.STRING);
    }

    @Override
    public @Nullable String condition() {
        return cursor.scalar("condition", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> dependencies(
            final Function<GitLabPackageHelmDependencyTypeSelector, R> selection) {
        return cursor.list(
                "dependencies", child -> selection.apply(new GitLabPackageHelmDependencyTypeSelectorImpl(child)));
    }

    @Override
    public @Nullable Boolean deprecated() {
        return cursor.scalar("deprecated", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public @Nullable String home() {
        return cursor.scalar("home", LeafType.STRING);
    }

    @Override
    public @Nullable String icon() {
        return cursor.scalar("icon", LeafType.STRING);
    }

    @Override
    public List<String> keywords() {
        return cursor.scalarList("keywords", LeafType.STRING);
    }

    @Override
    public @Nullable String kubeVersion() {
        return cursor.scalar("kubeVersion", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> maintainers(
            final Function<GitLabPackageHelmMaintainerTypeSelector, R> selection) {
        return cursor.list(
                "maintainers", child -> selection.apply(new GitLabPackageHelmMaintainerTypeSelectorImpl(child)));
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public List<String> sources() {
        return cursor.scalarList("sources", LeafType.STRING);
    }

    @Override
    public @Nullable String tags() {
        return cursor.scalar("tags", LeafType.STRING);
    }

    @Override
    public @Nullable String type() {
        return cursor.scalar("type", LeafType.STRING);
    }

    @Override
    public String version() {
        return cursor.requiredScalar("version", LeafType.STRING);
    }
}
