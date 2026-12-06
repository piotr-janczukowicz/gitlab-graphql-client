package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;

@ValueUnion(
        string = GitLabPayloadAlertFieldPathSegment.Text.class,
        integer = GitLabPayloadAlertFieldPathSegment.IntegerValue.class,
        unknown = GitLabPayloadAlertFieldPathSegmentUnknown.class)
public sealed interface GitLabPayloadAlertFieldPathSegment
        permits GitLabPayloadAlertFieldPathSegment.Text,
                GitLabPayloadAlertFieldPathSegment.IntegerValue,
                GitLabPayloadAlertFieldPathSegmentUnknown {

    static GitLabPayloadAlertFieldPathSegment of(final String value) {
        return new Text(value);
    }

    static GitLabPayloadAlertFieldPathSegment of(final long value) {
        return new IntegerValue(value);
    }

    record Text(@JsonValue String value) implements GitLabPayloadAlertFieldPathSegment {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }
    }

    record IntegerValue(@JsonValue long value) implements GitLabPayloadAlertFieldPathSegment {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public IntegerValue {
            // The value needs no check; this constructor marks the JSON value as the whole record.
        }
    }
}
