package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCustomFieldSelectOptionInputTest {

    @Test
    void constructor_shouldRefuseNull_whenValueIsNull() {
        final GitLabCustomFieldSelectOptionInputBuilder builder = GitLabCustomFieldSelectOptionInputBuilder.builder(
                        ModelCatalogFixtures.customFieldSelectOptionInput())
                .value(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabCustomFieldSelectOptionInput input =
                GitLabCustomFieldSelectOptionInputBuilder.builder().value("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("value", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabCustomFieldSelectOptionInput input = GitLabCustomFieldSelectOptionInputBuilder.builder()
                .id("x")
                .value("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"), entry("value", "x"));
    }
}
