package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEscalationRuleStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEscalationRuleTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIncidentManagementOncallScheduleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabEscalationRuleTypeSelectorImpl implements GitLabEscalationRuleTypeSelector {

    private final Cursor cursor;

    GitLabEscalationRuleTypeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer elapsedTimeSeconds() {
        return cursor.scalar("elapsedTimeSeconds", LeafType.INT);
    }

    @Override
    public @Nullable String id() {
        return cursor.scalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R oncallSchedule(
            final Function<GitLabIncidentManagementOncallScheduleSelector, R> selection) {
        return cursor.object(
                "oncallSchedule",
                child -> selection.apply(new GitLabIncidentManagementOncallScheduleSelectorImpl(child)));
    }

    @Override
    public @Nullable GitLabEscalationRuleStatus status() {
        return cursor.scalar(
                "status", LeafType.ofEnum(GitLabEscalationRuleStatus::of, GitLabEscalationRuleStatus.ACKNOWLEDGED));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R user(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("user", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }
}
