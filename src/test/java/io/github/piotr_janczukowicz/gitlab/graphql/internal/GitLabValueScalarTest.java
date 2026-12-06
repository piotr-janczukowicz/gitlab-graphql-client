package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiInputsValue;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiInputsValueUnknown;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPayloadAlertFieldPathSegment;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPayloadAlertFieldPathSegmentUnknown;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

@UnitTest
class GitLabValueScalarTest {

    private static Stream<Arguments> branches() {
        return Stream.of(
                Arguments.of(
                        GitLabJson.Text.class, LeafType.ofValueUnion(GitLabJson.class, GitLabJson.of("")), "\"text\""),
                Arguments.of(
                        GitLabJson.DecimalValue.class,
                        LeafType.ofValueUnion(GitLabJson.class, GitLabJson.of("")),
                        "1.5"),
                Arguments.of(GitLabJson.Flag.class, LeafType.ofValueUnion(GitLabJson.class, GitLabJson.of("")), "true"),
                Arguments.of(
                        GitLabJson.Values.class,
                        LeafType.ofValueUnion(GitLabJson.class, GitLabJson.of("")),
                        "[\"a\", \"b\"]"),
                Arguments.of(
                        GitLabJson.Fields.class,
                        LeafType.ofValueUnion(GitLabJson.class, GitLabJson.of("")),
                        "{\"key\": \"value\"}"),
                Arguments.of(
                        GitLabCiInputsValue.Text.class,
                        LeafType.ofValueUnion(GitLabCiInputsValue.class, GitLabCiInputsValue.of("")),
                        "\"text\""),
                Arguments.of(
                        GitLabCiInputsValue.Values.class,
                        LeafType.ofValueUnion(GitLabCiInputsValue.class, GitLabCiInputsValue.of("")),
                        "[\"a\", \"b\"]"),
                Arguments.of(
                        GitLabCiInputsValue.DecimalValue.class,
                        LeafType.ofValueUnion(GitLabCiInputsValue.class, GitLabCiInputsValue.of("")),
                        "1.5"),
                Arguments.of(
                        GitLabCiInputsValue.Flag.class,
                        LeafType.ofValueUnion(GitLabCiInputsValue.class, GitLabCiInputsValue.of("")),
                        "true"),
                Arguments.of(
                        GitLabCiInputsValueUnknown.class,
                        LeafType.ofValueUnion(GitLabCiInputsValue.class, GitLabCiInputsValue.of("")),
                        "{\"unrecognized_field\": \"unrecognized\"}"),
                Arguments.of(
                        GitLabPayloadAlertFieldPathSegment.Text.class,
                        LeafType.ofValueUnion(
                                GitLabPayloadAlertFieldPathSegment.class, GitLabPayloadAlertFieldPathSegment.of("")),
                        "\"text\""),
                Arguments.of(
                        GitLabPayloadAlertFieldPathSegment.IntegerValue.class,
                        LeafType.ofValueUnion(
                                GitLabPayloadAlertFieldPathSegment.class, GitLabPayloadAlertFieldPathSegment.of("")),
                        "2"),
                Arguments.of(
                        GitLabPayloadAlertFieldPathSegmentUnknown.class,
                        LeafType.ofValueUnion(
                                GitLabPayloadAlertFieldPathSegment.class, GitLabPayloadAlertFieldPathSegment.of("")),
                        "{\"unrecognized_field\": \"unrecognized\"}"));
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("branches")
    void read_shouldGiveTheBranchThatWritesTheSameJson_whenItTakesTheValue(
            final Class<?> branch, final LeafType<?> type, final String json) {
        final JsonMapper mapper = JsonMapper.builder().build();
        final JsonNode tree = mapper.readTree(json);

        final Object value = type.read(tree);
        final JsonNode written = mapper.readTree(mapper.writeValueAsString(value));

        assertSoftly(softly -> {
            softly.assertThat(value).isInstanceOf(branch);
            softly.assertThat(written).isEqualTo(tree);
        });
    }
}
