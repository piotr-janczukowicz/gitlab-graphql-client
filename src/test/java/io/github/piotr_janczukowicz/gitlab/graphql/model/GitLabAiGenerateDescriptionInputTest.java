package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiGenerateDescriptionInputTest {

    @Test
    void constructor_shouldRefuseNull_whenResourceIdIsNull() {
        final GitLabAiGenerateDescriptionInputBuilder builder = GitLabAiGenerateDescriptionInputBuilder.builder(
                        ModelCatalogFixtures.aiGenerateDescriptionInput())
                .resourceId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("resourceId");
    }

    @Test
    void constructor_shouldRefuseNull_whenContentIsNull() {
        final GitLabAiGenerateDescriptionInputBuilder builder = GitLabAiGenerateDescriptionInputBuilder.builder(
                        ModelCatalogFixtures.aiGenerateDescriptionInput())
                .content(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("content");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabAiGenerateDescriptionInput input = GitLabAiGenerateDescriptionInputBuilder.builder()
                .resourceId("x")
                .content("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("resourceId", "x"), entry("content", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAiGenerateDescriptionInput input = GitLabAiGenerateDescriptionInputBuilder.builder()
                .resourceId("x")
                .content("x")
                .descriptionTemplateName("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("resourceId", "x"), entry("content", "x"), entry("descriptionTemplateName", "x"));
    }
}
