package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.math.BigDecimal;
import java.util.List;

@ValueUnion(
        string = GitLabCiInputsValue.Text.class,
        number = GitLabCiInputsValue.DecimalValue.class,
        flag = GitLabCiInputsValue.Flag.class,
        array = GitLabCiInputsValue.Values.class,
        unknown = GitLabCiInputsValueUnknown.class)
public sealed interface GitLabCiInputsValue
        permits GitLabCiInputsValue.Text,
                GitLabCiInputsValue.Values,
                GitLabCiInputsValue.DecimalValue,
                GitLabCiInputsValue.Flag,
                GitLabCiInputsValueUnknown {

    static GitLabCiInputsValue of(final String value) {
        return new Text(value);
    }

    static GitLabCiInputsValue of(final List<Object> values) {
        return new Values(values);
    }

    static GitLabCiInputsValue of(final BigDecimal value) {
        return new DecimalValue(value);
    }

    static GitLabCiInputsValue of(final boolean value) {
        return new Flag(value);
    }

    record Text(@JsonValue String value) implements GitLabCiInputsValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }
    }

    record Values(@JsonValue List<Object> values) implements GitLabCiInputsValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Values {
            values = ListUtils.deepCopy(requireNonNull(values, "values"));
        }
    }

    record DecimalValue(@JsonValue BigDecimal value) implements GitLabCiInputsValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public DecimalValue {
            requireNonNull(value, "value");
        }
    }

    record Flag(@JsonValue boolean value) implements GitLabCiInputsValue {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Flag {
            // The value needs no check; this constructor marks the JSON value as the whole record.
        }
    }
}
