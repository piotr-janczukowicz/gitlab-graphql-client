package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabReleaseAssetLinkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabReleaseAssetLinkType;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabReleaseAssetLinkSelectorImpl implements GitLabReleaseAssetLinkSelector {

    private final Cursor cursor;

    GitLabReleaseAssetLinkSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String directAssetPath() {
        return cursor.scalar("directAssetPath", LeafType.STRING);
    }

    @Override
    public @Nullable String directAssetUrl() {
        return cursor.scalar("directAssetUrl", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabReleaseAssetLinkType linkType() {
        return cursor.scalar(
                "linkType", LeafType.ofEnum(GitLabReleaseAssetLinkType::of, GitLabReleaseAssetLinkType.OTHER));
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public @Nullable String url() {
        return cursor.scalar("url", LeafType.STRING);
    }
}
