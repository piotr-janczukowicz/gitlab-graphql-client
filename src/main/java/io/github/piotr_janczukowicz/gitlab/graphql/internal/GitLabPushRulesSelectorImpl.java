package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPushRulesSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabPushRulesSelectorImpl implements GitLabPushRulesSelector {

    private final Cursor cursor;

    GitLabPushRulesSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String authorEmailRegex() {
        return cursor.scalar("authorEmailRegex", LeafType.STRING);
    }

    @Override
    public @Nullable String branchNameRegex() {
        return cursor.scalar("branchNameRegex", LeafType.STRING);
    }

    @Override
    public boolean commitCommitterCheck() {
        return cursor.requiredScalar("commitCommitterCheck", LeafType.BOOLEAN);
    }

    @Override
    public boolean commitCommitterNameCheck() {
        return cursor.requiredScalar("commitCommitterNameCheck", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String commitMessageNegativeRegex() {
        return cursor.scalar("commitMessageNegativeRegex", LeafType.STRING);
    }

    @Override
    public @Nullable String commitMessageRegex() {
        return cursor.scalar("commitMessageRegex", LeafType.STRING);
    }

    @Override
    public @Nullable Boolean denyDeleteTag() {
        return cursor.scalar("denyDeleteTag", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String fileNameRegex() {
        return cursor.scalar("fileNameRegex", LeafType.STRING);
    }

    @Override
    public @Nullable Integer maxFileSize() {
        return cursor.scalar("maxFileSize", LeafType.INT);
    }

    @Override
    public @Nullable Boolean memberCheck() {
        return cursor.scalar("memberCheck", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean preventSecrets() {
        return cursor.scalar("preventSecrets", LeafType.BOOLEAN);
    }

    @Override
    public boolean rejectNonDcoCommits() {
        return cursor.requiredScalar("rejectNonDcoCommits", LeafType.BOOLEAN);
    }

    @Override
    public boolean rejectUnsignedCommits() {
        return cursor.requiredScalar("rejectUnsignedCommits", LeafType.BOOLEAN);
    }
}
