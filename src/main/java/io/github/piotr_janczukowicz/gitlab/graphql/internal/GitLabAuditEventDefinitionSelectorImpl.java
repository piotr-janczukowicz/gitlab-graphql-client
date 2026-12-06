package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAuditEventDefinitionSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabAuditEventDefinitionSelectorImpl implements GitLabAuditEventDefinitionSelector {

    private final Cursor cursor;

    GitLabAuditEventDefinitionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String description() {
        return cursor.requiredScalar("description", LeafType.STRING);
    }

    @Override
    public String featureCategory() {
        return cursor.requiredScalar("featureCategory", LeafType.STRING);
    }

    @Override
    public @Nullable String introducedByIssue() {
        return cursor.scalar("introducedByIssue", LeafType.STRING);
    }

    @Override
    public @Nullable String introducedByMr() {
        return cursor.scalar("introducedByMr", LeafType.STRING);
    }

    @Override
    public String milestone() {
        return cursor.requiredScalar("milestone", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public boolean savedToDatabase() {
        return cursor.requiredScalar("savedToDatabase", LeafType.BOOLEAN);
    }

    @Override
    public boolean streamed() {
        return cursor.requiredScalar("streamed", LeafType.BOOLEAN);
    }
}
