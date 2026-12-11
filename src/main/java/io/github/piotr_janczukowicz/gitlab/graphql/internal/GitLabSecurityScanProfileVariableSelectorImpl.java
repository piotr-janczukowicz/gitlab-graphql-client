package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanProfileTriggerType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanProfileVariableOptionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanProfileVariableSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanProfileVariableValueType;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabSecurityScanProfileVariableSelectorImpl implements GitLabSecurityScanProfileVariableSelector {

    private final Cursor cursor;

    GitLabSecurityScanProfileVariableSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String ciKeyword() {
        return cursor.scalar("ciKeyword", LeafType.STRING);
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public @Nullable String envVar() {
        return cursor.scalar("envVar", LeafType.STRING);
    }

    @Override
    public @Nullable String inputName() {
        return cursor.scalar("inputName", LeafType.STRING);
    }

    @Override
    public String key() {
        return cursor.requiredScalar("key", LeafType.STRING);
    }

    @Override
    public @Nullable String label() {
        return cursor.scalar("label", LeafType.STRING);
    }

    @Override
    public @Nullable Integer max() {
        return cursor.scalar("max", LeafType.INT);
    }

    @Override
    public @Nullable Integer min() {
        return cursor.scalar("min", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> List<R> options(
            final Function<GitLabSecurityScanProfileVariableOptionSelector, R> selection) {
        return cursor.list(
                "options", child -> selection.apply(new GitLabSecurityScanProfileVariableOptionSelectorImpl(child)));
    }

    @Override
    public @Nullable String placeholder() {
        return cursor.scalar("placeholder", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabScanProfileTriggerType triggerType() {
        return cursor.scalar(
                "triggerType",
                LeafType.ofEnum(
                        GitLabScanProfileTriggerType::of, GitLabScanProfileTriggerType.DEFAULT_BRANCH_PIPELINE));
    }

    @Override
    public @Nullable GitLabSecurityScanProfileVariableValueType valueType() {
        return cursor.scalar(
                "valueType",
                LeafType.ofEnum(
                        GitLabSecurityScanProfileVariableValueType::of,
                        GitLabSecurityScanProfileVariableValueType.BOOLEAN));
    }
}
