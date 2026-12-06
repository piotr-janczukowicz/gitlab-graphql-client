package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabAlertManagementPayloadAlertFieldInput(
        GitLabAlertManagementPayloadAlertFieldName fieldName,
        List<GitLabPayloadAlertFieldPathSegment> path,
        @Nullable String label,
        GitLabAlertManagementPayloadAlertFieldType type) {
    public GitLabAlertManagementPayloadAlertFieldInput {
        requireNonNull(fieldName, "fieldName");
        path = ListUtils.copyOf(path, "path");
        requireNonNull(type, "type");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("fieldName", fieldName, GitLabAlertManagementPayloadAlertFieldName::value)
                .value("path", path)
                .value("label", label)
                .value("type", type, GitLabAlertManagementPayloadAlertFieldType::value)
                .build();
    }
}
