package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyFirewallEnforcementState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyFirewallEnforcementStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyFirewallMonitoringReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDependencyFirewallEnforcementStatusSelectorImpl
        implements GitLabDependencyFirewallEnforcementStatusSelector {

    private final Cursor cursor;

    GitLabDependencyFirewallEnforcementStatusSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R changedBy(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("changedBy", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public @Nullable GitLabDependencyFirewallMonitoringReason reason() {
        return cursor.scalar(
                "reason",
                LeafType.ofEnum(
                        GitLabDependencyFirewallMonitoringReason::of,
                        GitLabDependencyFirewallMonitoringReason.TOGGLE_OFF));
    }

    @Override
    public @Nullable Instant since() {
        return cursor.scalar("since", LeafType.INSTANT);
    }

    @Override
    public GitLabDependencyFirewallEnforcementState state() {
        return cursor.requiredScalar(
                "state",
                LeafType.ofEnum(
                        GitLabDependencyFirewallEnforcementState::of,
                        GitLabDependencyFirewallEnforcementState.ENFORCING));
    }
}
