package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiConfigIncludeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiConfigIncludeType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabCiConfigIncludeSelectorImpl implements GitLabCiConfigIncludeSelector {

    private final Cursor cursor;

    GitLabCiConfigIncludeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String blob() {
        return cursor.scalar("blob", LeafType.STRING);
    }

    @Override
    public @Nullable String contextProject() {
        return cursor.scalar("contextProject", LeafType.STRING);
    }

    @Override
    public @Nullable String contextSha() {
        return cursor.scalar("contextSha", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabJson extra() {
        return cursor.scalar("extra", LeafType.ofValueUnion(GitLabJson.class, GitLabJson.of("")));
    }

    @Override
    public @Nullable String location() {
        return cursor.scalar("location", LeafType.STRING);
    }

    @Override
    public @Nullable String raw() {
        return cursor.scalar("raw", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabCiConfigIncludeType type() {
        return cursor.scalar("type", LeafType.ofEnum(GitLabCiConfigIncludeType::of, GitLabCiConfigIncludeType.REMOTE));
    }
}
