package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanProfileTriggerSettingSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanProfileTriggerType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanProfileTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanProfileType;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabScanProfileTypeSelectorImpl implements GitLabScanProfileTypeSelector {

    private final Cursor cursor;

    GitLabScanProfileTypeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public GitLabJson configuration() {
        return cursor.requiredScalar("configuration", LeafType.ofValueUnion(GitLabJson.class, GitLabJson.of("")));
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public String description() {
        return cursor.requiredScalar("description", LeafType.STRING);
    }

    @Override
    public boolean gitlabRecommended() {
        return cursor.requiredScalar("gitlabRecommended", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String id() {
        return cursor.scalar("id", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public int projectCount() {
        return cursor.requiredScalar("projectCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer projectCountInNamespace() {
        return cursor.scalar("projectCountInNamespace", LeafType.INT);
    }

    @Override
    public GitLabSecurityScanProfileType scanType() {
        return cursor.requiredScalar(
                "scanType", LeafType.ofEnum(GitLabSecurityScanProfileType::of, GitLabSecurityScanProfileType.SAST));
    }

    @Override
    public <R extends @Nullable Object> List<R> triggerSettings(
            final Function<GitLabScanProfileTriggerSettingSelector, R> selection) {
        return cursor.requiredList(
                "triggerSettings", child -> selection.apply(new GitLabScanProfileTriggerSettingSelectorImpl(child)));
    }

    @Override
    public List<GitLabScanProfileTriggerType> triggers() {
        return cursor.requiredScalarList(
                "triggers",
                LeafType.ofEnum(
                        GitLabScanProfileTriggerType::of, GitLabScanProfileTriggerType.DEFAULT_BRANCH_PIPELINE));
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }
}
