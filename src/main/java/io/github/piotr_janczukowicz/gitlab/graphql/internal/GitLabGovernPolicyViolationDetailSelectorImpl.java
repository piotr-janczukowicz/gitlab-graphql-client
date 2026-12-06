package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGovernPolicyViolationDetailSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabGovernPolicyViolationDetailSelectorImpl implements GitLabGovernPolicyViolationDetailSelector {

    private final Cursor cursor;

    GitLabGovernPolicyViolationDetailSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable GitLabJson expected() {
        return cursor.scalar("expected", LeafType.ofValueUnion(GitLabJson.class, GitLabJson.of("")));
    }

    @Override
    public String path() {
        return cursor.requiredScalar("path", LeafType.STRING);
    }
}
