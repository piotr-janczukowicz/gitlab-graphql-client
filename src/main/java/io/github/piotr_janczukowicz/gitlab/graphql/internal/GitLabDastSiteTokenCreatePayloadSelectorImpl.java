package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastSiteProfileValidationStatusEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastSiteTokenCreatePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import org.jspecify.annotations.Nullable;

final class GitLabDastSiteTokenCreatePayloadSelectorImpl implements GitLabDastSiteTokenCreatePayloadSelector {

    private final Cursor cursor;

    GitLabDastSiteTokenCreatePayloadSelectorImpl(final Cursor cursor) {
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
    public @Nullable String id() {
        return cursor.scalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabDastSiteProfileValidationStatusEnum status() {
        return cursor.scalar(
                "status",
                LeafType.ofEnum(
                        GitLabDastSiteProfileValidationStatusEnum::of, GitLabDastSiteProfileValidationStatusEnum.NONE));
    }

    @Override
    public @Nullable String token() {
        return cursor.scalar("token", LeafType.STRING);
    }
}
