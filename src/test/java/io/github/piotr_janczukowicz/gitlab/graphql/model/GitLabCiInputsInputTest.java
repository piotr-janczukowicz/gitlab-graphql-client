package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiInputsInputTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabCiInputsInputBuilder builder = GitLabCiInputsInputBuilder.builder(
                        ModelCatalogFixtures.ciInputsInput())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenValueIsNull() {
        final GitLabCiInputsInputBuilder builder = GitLabCiInputsInputBuilder.builder(
                        ModelCatalogFixtures.ciInputsInput())
                .value(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabCiInputsInput input = GitLabCiInputsInputBuilder.builder()
                .name("x")
                .value(GitLabCiInputsValue.of("text"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("name", "x"), entry("value", GitLabCiInputsValue.of("text")));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabCiInputsInput input = GitLabCiInputsInputBuilder.builder()
                .name("x")
                .value(GitLabCiInputsValue.of("text"))
                .destroy(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("name", "x"), entry("value", GitLabCiInputsValue.of("text")), entry("destroy", true));
    }
}
