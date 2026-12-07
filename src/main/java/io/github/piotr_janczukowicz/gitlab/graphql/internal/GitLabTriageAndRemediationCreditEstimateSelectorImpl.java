package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTriageAndRemediationCreditEstimateSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTriageAndRemediationTriggerCreditEstimateSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabTriageAndRemediationCreditEstimateSelectorImpl
        implements GitLabTriageAndRemediationCreditEstimateSelector {

    private final Cursor cursor;

    GitLabTriageAndRemediationCreditEstimateSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean sampled() {
        return cursor.requiredScalar("sampled", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> List<R> triggers(
            final Function<GitLabTriageAndRemediationTriggerCreditEstimateSelector, R> selection) {
        return cursor.requiredList(
                "triggers",
                child -> selection.apply(new GitLabTriageAndRemediationTriggerCreditEstimateSelectorImpl(child)));
    }

    @Override
    public int windowDays() {
        return cursor.requiredScalar("windowDays", LeafType.INT);
    }
}
