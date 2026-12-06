package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTriageAndRemediationCapabilitySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTriageAndRemediationCoverageSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabTriageAndRemediationCoverageSelectorImpl implements GitLabTriageAndRemediationCoverageSelector {

    private final Cursor cursor;

    GitLabTriageAndRemediationCoverageSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> capabilities(
            final Function<GitLabTriageAndRemediationCapabilitySelector, R> selection) {
        return cursor.requiredList(
                "capabilities", child -> selection.apply(new GitLabTriageAndRemediationCapabilitySelectorImpl(child)));
    }
}
