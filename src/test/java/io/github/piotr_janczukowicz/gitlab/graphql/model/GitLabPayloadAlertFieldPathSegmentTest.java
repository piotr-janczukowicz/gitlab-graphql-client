package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPayloadAlertFieldPathSegmentTest {

    @Test
    void of_shouldGiveText() {
        final GitLabPayloadAlertFieldPathSegment value = GitLabPayloadAlertFieldPathSegment.of("text");

        assertThat(value).isEqualTo(new GitLabPayloadAlertFieldPathSegment.Text("text"));
    }

    @Test
    void of_shouldGiveIntegerValue() {
        final GitLabPayloadAlertFieldPathSegment value = GitLabPayloadAlertFieldPathSegment.of(2L);

        assertThat(value).isEqualTo(new GitLabPayloadAlertFieldPathSegment.IntegerValue(2L));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabPayloadAlertFieldPathSegment.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenGitLabPayloadAlertFieldPathSegmentUnknownValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabPayloadAlertFieldPathSegmentUnknown(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldKeepTheValue_whenGitLabPayloadAlertFieldPathSegmentUnknownIsGivenOne() {
        final GitLabPayloadAlertFieldPathSegmentUnknown value = new GitLabPayloadAlertFieldPathSegmentUnknown(true);

        assertThat((Boolean) value.value()).isTrue();
    }

    @Test
    void toString_shouldNameNoValue_whenGitLabPayloadAlertFieldPathSegmentUnknownHoldsAMap() {
        final GitLabPayloadAlertFieldPathSegmentUnknown unknown =
                new GitLabPayloadAlertFieldPathSegmentUnknown(Map.of("key", "secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitLabPayloadAlertFieldPathSegmentUnknown[keys=[key]]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitLabPayloadAlertFieldPathSegmentUnknownHoldsAList() {
        final GitLabPayloadAlertFieldPathSegmentUnknown unknown =
                new GitLabPayloadAlertFieldPathSegmentUnknown(List.of("secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitLabPayloadAlertFieldPathSegmentUnknown[type=List]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitLabPayloadAlertFieldPathSegmentUnknownHoldsAFlag() {
        final GitLabPayloadAlertFieldPathSegmentUnknown unknown = new GitLabPayloadAlertFieldPathSegmentUnknown(true);

        assertThat(unknown.toString()).isEqualTo("GitLabPayloadAlertFieldPathSegmentUnknown[type=Boolean]");
    }
}
