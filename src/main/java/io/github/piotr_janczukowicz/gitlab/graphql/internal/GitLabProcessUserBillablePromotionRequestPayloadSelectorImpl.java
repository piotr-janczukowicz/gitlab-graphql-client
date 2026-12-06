package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProcessUserBillablePromotionRequestPayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserPromotionStatusType;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import org.jspecify.annotations.Nullable;

final class GitLabProcessUserBillablePromotionRequestPayloadSelectorImpl
        implements GitLabProcessUserBillablePromotionRequestPayloadSelector {

    private final Cursor cursor;

    GitLabProcessUserBillablePromotionRequestPayloadSelectorImpl(final Cursor cursor) {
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
    public @Nullable GitLabUserPromotionStatusType result() {
        return cursor.scalar(
                "result", LeafType.ofEnum(GitLabUserPromotionStatusType::of, GitLabUserPromotionStatusType.SUCCESS));
    }
}
