package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceAvailableFeaturesSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabNamespaceAvailableFeaturesSelectorImpl implements GitLabNamespaceAvailableFeaturesSelector {

    private final Cursor cursor;

    GitLabNamespaceAvailableFeaturesSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean hasBlockedIssuesFeature() {
        return cursor.requiredScalar("hasBlockedIssuesFeature", LeafType.BOOLEAN);
    }

    @Override
    public boolean hasCustomFieldsFeature() {
        return cursor.requiredScalar("hasCustomFieldsFeature", LeafType.BOOLEAN);
    }

    @Override
    public boolean hasDesignManagementFeature() {
        return cursor.requiredScalar("hasDesignManagementFeature", LeafType.BOOLEAN);
    }

    @Override
    public boolean hasDuoRemoteFlowsFeature() {
        return cursor.requiredScalar("hasDuoRemoteFlowsFeature", LeafType.BOOLEAN);
    }

    @Override
    public boolean hasEpicsFeature() {
        return cursor.requiredScalar("hasEpicsFeature", LeafType.BOOLEAN);
    }

    @Override
    public boolean hasGroupBulkEditFeature() {
        return cursor.requiredScalar("hasGroupBulkEditFeature", LeafType.BOOLEAN);
    }

    @Override
    public boolean hasIssuableHealthStatusFeature() {
        return cursor.requiredScalar("hasIssuableHealthStatusFeature", LeafType.BOOLEAN);
    }

    @Override
    public boolean hasIssueWeightsFeature() {
        return cursor.requiredScalar("hasIssueWeightsFeature", LeafType.BOOLEAN);
    }

    @Override
    public boolean hasIterationsFeature() {
        return cursor.requiredScalar("hasIterationsFeature", LeafType.BOOLEAN);
    }

    @Override
    public boolean hasLinkedItemsEpicsFeature() {
        return cursor.requiredScalar("hasLinkedItemsEpicsFeature", LeafType.BOOLEAN);
    }

    @Override
    public boolean hasOkrsFeature() {
        return cursor.requiredScalar("hasOkrsFeature", LeafType.BOOLEAN);
    }

    @Override
    public boolean hasQualityManagementFeature() {
        return cursor.requiredScalar("hasQualityManagementFeature", LeafType.BOOLEAN);
    }

    @Override
    public boolean hasScopedLabelsFeature() {
        return cursor.requiredScalar("hasScopedLabelsFeature", LeafType.BOOLEAN);
    }

    @Override
    public boolean hasSubepicsFeature() {
        return cursor.requiredScalar("hasSubepicsFeature", LeafType.BOOLEAN);
    }

    @Override
    public boolean hasWorkItemStatusFeature() {
        return cursor.requiredScalar("hasWorkItemStatusFeature", LeafType.BOOLEAN);
    }
}
