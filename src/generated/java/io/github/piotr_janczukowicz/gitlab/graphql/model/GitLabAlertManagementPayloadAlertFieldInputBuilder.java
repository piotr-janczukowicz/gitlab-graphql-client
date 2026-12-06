package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabAlertManagementPayloadAlertFieldInputBuilder {

    private GitLabAlertManagementPayloadAlertFieldName fieldName;
    private List<GitLabPayloadAlertFieldPathSegment> path;
    private String label;
    private GitLabAlertManagementPayloadAlertFieldType type;

    private GitLabAlertManagementPayloadAlertFieldInputBuilder() {}

    public static GitLabAlertManagementPayloadAlertFieldInputBuilder builder() {
        return new GitLabAlertManagementPayloadAlertFieldInputBuilder();
    }

    public static GitLabAlertManagementPayloadAlertFieldInputBuilder builder(final GitLabAlertManagementPayloadAlertFieldInput from) {
        return new GitLabAlertManagementPayloadAlertFieldInputBuilder()
                .fieldName(from.fieldName())
                .path(from.path())
                .label(from.label())
                .type(from.type());
    }

    public GitLabAlertManagementPayloadAlertFieldInputBuilder fieldName(final GitLabAlertManagementPayloadAlertFieldName fieldName) {
        this.fieldName = fieldName;
        return this;
    }

    public GitLabAlertManagementPayloadAlertFieldInputBuilder path(final List<GitLabPayloadAlertFieldPathSegment> path) {
        this.path = path;
        return this;
    }

    public GitLabAlertManagementPayloadAlertFieldInputBuilder label(final String label) {
        this.label = label;
        return this;
    }

    public GitLabAlertManagementPayloadAlertFieldInputBuilder type(final GitLabAlertManagementPayloadAlertFieldType type) {
        this.type = type;
        return this;
    }

    public GitLabAlertManagementPayloadAlertFieldInput build() {
        return new GitLabAlertManagementPayloadAlertFieldInput(fieldName, path, label, type);
    }
}
