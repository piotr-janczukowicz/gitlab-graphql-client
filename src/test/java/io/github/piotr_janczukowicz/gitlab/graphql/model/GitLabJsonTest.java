package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabJsonTest {

    @Test
    void of_shouldGiveText() {
        final GitLabJson value = GitLabJson.of("text");

        assertThat(value).isEqualTo(new GitLabJson.Text("text"));
    }

    @Test
    void of_shouldGiveDecimalValue() {
        final GitLabJson value = GitLabJson.of(new BigDecimal("1.5"));

        assertThat(value).isEqualTo(new GitLabJson.DecimalValue(new BigDecimal("1.5")));
    }

    @Test
    void of_shouldGiveFlag() {
        final GitLabJson value = GitLabJson.of(true);

        assertThat(value).isEqualTo(new GitLabJson.Flag(true));
    }

    @Test
    void of_shouldGiveValues() {
        final GitLabJson value = GitLabJson.of(List.of("a", "b"));

        assertThat(value).isEqualTo(new GitLabJson.Values(List.of("a", "b")));
    }

    @Test
    void of_shouldGiveFields() {
        final GitLabJson value = GitLabJson.of(Map.of("key", "value"));

        assertThat(value).isEqualTo(new GitLabJson.Fields(Map.of("key", "value")));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabJson.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenDecimalValueValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabJson.DecimalValue(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenValuesValuesIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabJson.Values(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("values");
    }

    @Test
    void constructor_shouldKeepANullItem_whenValuesHasOne() {
        final GitLabJson.Values value = new GitLabJson.Values(Arrays.asList("a", null));

        assertThat(value.values()).containsExactly("a", null);
    }

    @Test
    void constructor_shouldCopyValues_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final List<Object> source = new ArrayList<>(List.of("a", nested));
        final GitLabJson.Values value = new GitLabJson.Values(source);

        source.clear();
        nested.clear();

        assertThat(value.values()).isEqualTo(List.of("a", Map.of("key", "value")));
    }

    @Test
    void constructor_shouldRefuseNull_whenFieldsFieldsIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabJson.Fields(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("fields");
    }

    @Test
    void constructor_shouldCopyFields_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new LinkedHashMap<>();
        source.put("key", null);
        source.put("nested", nested);
        final GitLabJson.Fields value = new GitLabJson.Fields(source);

        source.clear();
        nested.clear();

        assertThat(value.fields()).containsExactly(entry("key", null), entry("nested", Map.of("key", "value")));
    }
}
