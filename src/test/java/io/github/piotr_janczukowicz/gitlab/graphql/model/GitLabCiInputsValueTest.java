package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiInputsValueTest {

    @Test
    void of_shouldGiveText() {
        final GitLabCiInputsValue value = GitLabCiInputsValue.of("text");

        assertThat(value).isEqualTo(new GitLabCiInputsValue.Text("text"));
    }

    @Test
    void of_shouldGiveValues() {
        final GitLabCiInputsValue value = GitLabCiInputsValue.of(List.of("a", "b"));

        assertThat(value).isEqualTo(new GitLabCiInputsValue.Values(List.of("a", "b")));
    }

    @Test
    void of_shouldGiveDecimalValue() {
        final GitLabCiInputsValue value = GitLabCiInputsValue.of(new BigDecimal("1.5"));

        assertThat(value).isEqualTo(new GitLabCiInputsValue.DecimalValue(new BigDecimal("1.5")));
    }

    @Test
    void of_shouldGiveFlag() {
        final GitLabCiInputsValue value = GitLabCiInputsValue.of(true);

        assertThat(value).isEqualTo(new GitLabCiInputsValue.Flag(true));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabCiInputsValue.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenDecimalValueValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabCiInputsValue.DecimalValue(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenValuesValuesIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabCiInputsValue.Values(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("values");
    }

    @Test
    void constructor_shouldKeepANullItem_whenValuesHasOne() {
        final GitLabCiInputsValue.Values value = new GitLabCiInputsValue.Values(Arrays.asList("a", null));

        assertThat(value.values()).containsExactly("a", null);
    }

    @Test
    void constructor_shouldCopyValues_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final List<Object> source = new ArrayList<>(List.of("a", nested));
        final GitLabCiInputsValue.Values value = new GitLabCiInputsValue.Values(source);

        source.clear();
        nested.clear();

        assertThat(value.values()).isEqualTo(List.of("a", Map.of("key", "value")));
    }

    @Test
    void constructor_shouldRefuseNull_whenGitLabCiInputsValueUnknownValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabCiInputsValueUnknown(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldKeepTheValue_whenGitLabCiInputsValueUnknownIsGivenOne() {
        final GitLabCiInputsValueUnknown value = new GitLabCiInputsValueUnknown(true);

        assertThat((Boolean) value.value()).isTrue();
    }

    @Test
    void toString_shouldNameNoValue_whenGitLabCiInputsValueUnknownHoldsAMap() {
        final GitLabCiInputsValueUnknown unknown = new GitLabCiInputsValueUnknown(Map.of("key", "secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitLabCiInputsValueUnknown[keys=[key]]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitLabCiInputsValueUnknownHoldsAList() {
        final GitLabCiInputsValueUnknown unknown = new GitLabCiInputsValueUnknown(List.of("secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitLabCiInputsValueUnknown[type=List]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitLabCiInputsValueUnknownHoldsAFlag() {
        final GitLabCiInputsValueUnknown unknown = new GitLabCiInputsValueUnknown(true);

        assertThat(unknown.toString()).isEqualTo("GitLabCiInputsValueUnknown[type=Boolean]");
    }
}
