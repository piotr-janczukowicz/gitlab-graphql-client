package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;
import io.github.piotr_janczukowicz.util.ListUtils;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@ValueUnion(
        string = GitLabJson.Text.class,
        number = GitLabJson.DecimalValue.class,
        flag = GitLabJson.Flag.class,
        array = GitLabJson.Values.class,
        object = GitLabJson.Fields.class)
public sealed interface GitLabJson {

    static GitLabJson of(final String value) {
        return new Text(value);
    }

    static GitLabJson of(final BigDecimal value) {
        return new DecimalValue(value);
    }

    static GitLabJson of(final boolean value) {
        return new Flag(value);
    }

    static GitLabJson of(final List<Object> values) {
        return new Values(values);
    }

    static GitLabJson of(final Map<String, Object> fields) {
        return new Fields(fields);
    }

    record Text(@JsonValue String value) implements GitLabJson {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }
    }

    record DecimalValue(@JsonValue BigDecimal value) implements GitLabJson {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public DecimalValue {
            requireNonNull(value, "value");
        }
    }

    record Flag(@JsonValue boolean value) implements GitLabJson {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Flag {
            // The value needs no check; this constructor marks the JSON value as the whole record.
        }
    }

    record Values(@JsonValue List<Object> values) implements GitLabJson {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Values {
            values = ListUtils.deepCopy(requireNonNull(values, "values"));
        }
    }

    record Fields(@JsonValue Map<String, Object> fields) implements GitLabJson {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Fields {
            fields = MapUtils.deepCopy(requireNonNull(fields, "fields"));
        }
    }
}
