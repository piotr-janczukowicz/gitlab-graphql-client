package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectNamespaceMetadataSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabProjectNamespaceMetadataSelectorImpl implements GitLabProjectNamespaceMetadataSelector {

    private final Cursor cursor;

    GitLabProjectNamespaceMetadataSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String defaultBranch() {
        return cursor.scalar("defaultBranch", LeafType.STRING);
    }

    @Override
    public @Nullable String groupId() {
        return cursor.scalar("groupId", LeafType.STRING);
    }

    @Override
    public @Nullable String initialSort() {
        return cursor.scalar("initialSort", LeafType.STRING);
    }

    @Override
    public @Nullable Boolean isIssueRepositioningDisabled() {
        return cursor.scalar("isIssueRepositioningDisabled", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String maxAttachmentSize() {
        return cursor.scalar("maxAttachmentSize", LeafType.STRING);
    }

    @Override
    public @Nullable Boolean showNewWorkItem() {
        return cursor.scalar("showNewWorkItem", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean timeTrackingLimitToHours() {
        return cursor.scalar("timeTrackingLimitToHours", LeafType.BOOLEAN);
    }
}
