package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementPayloadAlertFieldName;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementPayloadAlertFieldType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementPayloadAlertMappingFieldSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPayloadAlertFieldPathSegment;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import org.jspecify.annotations.Nullable;

final class GitLabAlertManagementPayloadAlertMappingFieldSelectorImpl
        implements GitLabAlertManagementPayloadAlertMappingFieldSelector {

    private final Cursor cursor;

    GitLabAlertManagementPayloadAlertMappingFieldSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable GitLabAlertManagementPayloadAlertFieldName fieldName() {
        return cursor.scalar(
                "fieldName",
                LeafType.ofEnum(
                        GitLabAlertManagementPayloadAlertFieldName::of,
                        GitLabAlertManagementPayloadAlertFieldName.TITLE));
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
