package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import org.jspecify.annotations.Nullable;

public interface GitLabAlertManagementPayloadAlertMappingFieldSelector {

    @Nullable GitLabAlertManagementPayloadAlertFieldName fieldName();

    @Nullable String label();

    List<GitLabPayloadAlertFieldPathSegment> path();

    @Nullable GitLabAlertManagementPayloadAlertFieldType type();
}
