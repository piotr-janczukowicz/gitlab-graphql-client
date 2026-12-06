package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerExpirationPolicyCadenceEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerExpirationPolicyKeepEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerExpirationPolicyOlderThanEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerTagsExpirationPolicySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

final class GitLabContainerTagsExpirationPolicySelectorImpl implements GitLabContainerTagsExpirationPolicySelector {

    private final Cursor cursor;

    GitLabContainerTagsExpirationPolicySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable GitLabContainerExpirationPolicyCadenceEnum cadence() {
        return cursor.scalar(
                "cadence",
                LeafType.ofEnum(
                        GitLabContainerExpirationPolicyCadenceEnum::of,
                        GitLabContainerExpirationPolicyCadenceEnum.EVERY_DAY));
    }

    @Override
    public @Nullable Instant createdAt() {
        return cursor.scalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public boolean enabled() {
        return cursor.requiredScalar("enabled", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable GitLabContainerExpirationPolicyKeepEnum keepN() {
        return cursor.scalar(
                "keepN",
                LeafType.ofEnum(
                        GitLabContainerExpirationPolicyKeepEnum::of, GitLabContainerExpirationPolicyKeepEnum.ONE_TAG));
    }

    @Override
    public @Nullable String nameRegex() {
        return cursor.scalar("nameRegex", LeafType.STRING);
    }

    @Override
    public @Nullable String nameRegexKeep() {
        return cursor.scalar("nameRegexKeep", LeafType.STRING);
    }

    @Override
    public @Nullable Instant nextRunAt() {
        return cursor.scalar("nextRunAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable GitLabContainerExpirationPolicyOlderThanEnum olderThan() {
        return cursor.scalar(
                "olderThan",
                LeafType.ofEnum(
                        GitLabContainerExpirationPolicyOlderThanEnum::of,
                        GitLabContainerExpirationPolicyOlderThanEnum.ONE_DAY));
    }

    @Override
    public @Nullable Instant updatedAt() {
        return cursor.scalar("updatedAt", LeafType.INSTANT);
    }
}
