package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastSiteProfileValidationStatusEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastSiteValidationSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

final class GitLabDastSiteValidationSelectorImpl implements GitLabDastSiteValidationSelector {

    private final Cursor cursor;

    GitLabDastSiteValidationSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable String normalizedTargetUrl() {
        return cursor.scalar("normalizedTargetUrl", LeafType.STRING);
    }

    @Override
    public GitLabDastSiteProfileValidationStatusEnum status() {
        return cursor.requiredScalar(
                "status",
                LeafType.ofEnum(
                        GitLabDastSiteProfileValidationStatusEnum::of, GitLabDastSiteProfileValidationStatusEnum.NONE));
    }

    @Override
    public @Nullable Instant validationStartedAt() {
        return cursor.scalar("validationStartedAt", LeafType.INSTANT);
    }
}
