package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiCurrentFileInputTest {

    @Test
    void constructor_shouldRefuseNull_whenFileNameIsNull() {
        final GitLabAiCurrentFileInputBuilder builder = GitLabAiCurrentFileInputBuilder.builder(
                        ModelCatalogFixtures.aiCurrentFileInput())
                .fileName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("fileName");
    }

    @Test
    void constructor_shouldRefuseNull_whenSelectedTextIsNull() {
        final GitLabAiCurrentFileInputBuilder builder = GitLabAiCurrentFileInputBuilder.builder(
                        ModelCatalogFixtures.aiCurrentFileInput())
                .selectedText(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("selectedText");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabAiCurrentFileInput input = GitLabAiCurrentFileInputBuilder.builder()
                .fileName("x")
                .selectedText("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("fileName", "x"), entry("selectedText", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAiCurrentFileInput input = GitLabAiCurrentFileInputBuilder.builder()
                .fileName("x")
                .selectedText("x")
                .contentAboveCursor("x")
                .contentBelowCursor("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("fileName", "x"),
                        entry("selectedText", "x"),
                        entry("contentAboveCursor", "x"),
                        entry("contentBelowCursor", "x"));
    }
}
