package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetDefinitionSelector;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemTypeSelectorImpl implements GitLabWorkItemTypeSelector {

    private final Cursor cursor;

    GitLabWorkItemTypeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Boolean archived() {
        return cursor.scalar("archived", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean canPromoteToObjective() {
        return cursor.scalar("canPromoteToObjective", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean canUserCreateItems() {
        return cursor.scalar("canUserCreateItems", LeafType.BOOLEAN);
    }

    @Override
    public boolean enabled() {
        return cursor.requiredScalar("enabled", LeafType.BOOLEAN);
    }

    @Override
    public boolean enabledByDefaultForNewNamespaces() {
        return cursor.requiredScalar("enabledByDefaultForNewNamespaces", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String iconName() {
        return cursor.scalar("iconName", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable Boolean isConfigurable() {
        return cursor.scalar("isConfigurable", LeafType.BOOLEAN);
    }

    @Override
    public boolean isFilterableBoardView() {
        return cursor.requiredScalar("isFilterableBoardView", LeafType.BOOLEAN);
    }

    @Override
    public boolean isFilterableListView() {
        return cursor.requiredScalar("isFilterableListView", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean isGroupWorkItemType() {
        return cursor.scalar("isGroupWorkItemType", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean isIncidentManagement() {
        return cursor.scalar("isIncidentManagement", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean isServiceDesk() {
        return cursor.scalar("isServiceDesk", LeafType.BOOLEAN);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> supportedConversionTypes(
            final Function<GitLabWorkItemTypeSelector, R> selection) {
        return cursor.list(
                "supportedConversionTypes", child -> selection.apply(new GitLabWorkItemTypeSelectorImpl(child)));
    }

    @Override
    public @Nullable Boolean supportsMoveAction() {
        return cursor.scalar("supportsMoveAction", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean supportsRoadmapView() {
        return cursor.scalar("supportsRoadmapView", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> List<R> unavailableWidgetsOnConversion(
            final String target, final Function<GitLabWorkItemWidgetDefinitionSelector, R> selection) {
        requireNonNull(target, "target");
        return cursor.list(
                "unavailableWidgetsOnConversion",
                child -> selection.apply(new GitLabWorkItemWidgetDefinitionSelectorImpl(child)),
                Argument.of("target", "WorkItemsTypeID!", target));
    }

    @Override
    public @Nullable Boolean useIssueView() {
        return cursor.scalar("useIssueView", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean visibleInSettings() {
        return cursor.scalar("visibleInSettings", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> List<R> widgetDefinitions(
            final Function<GitLabWorkItemWidgetDefinitionSelector, R> selection) {
        return cursor.list(
                "widgetDefinitions", child -> selection.apply(new GitLabWorkItemWidgetDefinitionSelectorImpl(child)));
    }
}
