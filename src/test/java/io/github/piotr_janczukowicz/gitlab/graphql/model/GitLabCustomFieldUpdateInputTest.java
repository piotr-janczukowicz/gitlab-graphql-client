package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCustomFieldUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabCustomFieldUpdateInputBuilder builder = GitLabCustomFieldUpdateInputBuilder.builder(
                        ModelCatalogFixtures.customFieldUpdateInput())
                .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabCustomFieldUpdateInput input =
                GitLabCustomFieldUpdateInputBuilder.builder().id("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabCustomFieldUpdateInput input = GitLabCustomFieldUpdateInputBuilder.builder()
                .clientMutationId("x")
                .id("x")
                .name("x")
                .selectOptions(List.of(GitLabCustomFieldSelectOptionInputBuilder.builder()
                        .value("x")
                        .build()))
                .workItemTypeIds(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("id", "x"),
                        entry("name", "x"),
                        entry("selectOptions", List.of(Map.ofEntries(entry("value", "x")))),
                        entry("workItemTypeIds", List.of("x")));
    }
}
