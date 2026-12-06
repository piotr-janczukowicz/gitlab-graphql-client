package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementPayloadAlertFieldSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementPayloadAlertFieldType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPayloadAlertFieldPathSegment;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import org.jspecify.annotations.Nullable;

final class GitLabAlertManagementPayloadAlertFieldSelectorImpl
        implements GitLabAlertManagementPayloadAlertFieldSelector {

    private final Cursor cursor;

    GitLabAlertManagementPayloadAlertFieldSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String label() {
        return cursor.scalar("label", LeafType.STRING);
    }

    @Override
    public List<GitLabPayloadAlertFieldPathSegment> path() {
        return cursor.scalarList(
                "path",
                LeafType.ofValueUnion(
                        GitLabPayloadAlertFieldPathSegment.class, GitLabPayloadAlertFieldPathSegment.of("")));
    }

    @Override
    public @Nullable GitLabAlertManagementPayloadAlertFieldType type() {
        return cursor.scalar(
                "type",
                LeafType.ofEnum(
                        GitLabAlertManagementPayloadAlertFieldType::of,
                        GitLabAlertManagementPayloadAlertFieldType.ARRAY));
    }
}
