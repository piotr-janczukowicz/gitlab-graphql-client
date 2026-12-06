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
class GitLabDastProfileUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabDastProfileUpdateInputBuilder builder = GitLabDastProfileUpdateInputBuilder.builder(
                        ModelCatalogFixtures.dastProfileUpdateInput())
                .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabDastProfileUpdateInput input =
                GitLabDastProfileUpdateInputBuilder.builder().id("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabDastProfileUpdateInput input = GitLabDastProfileUpdateInputBuilder.builder()
                .clientMutationId("x")
                .id("x")
                .fullPath("x")
                .dastProfileSchedule(
                        GitLabDastProfileScheduleInputBuilder.builder().build())
                .name("x")
                .description("x")
                .branchName("x")
                .dastSiteProfileId("x")
                .dastScannerProfileId("x")
                .runAfterUpdate(true)
                .tagList(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("id", "x"),
                        entry("fullPath", "x"),
                        entry("dastProfileSchedule", Map.ofEntries()),
                        entry("name", "x"),
                        entry("description", "x"),
                        entry("branchName", "x"),
                        entry("dastSiteProfileId", "x"),
                        entry("dastScannerProfileId", "x"),
                        entry("runAfterUpdate", true),
                        entry("tagList", List.of("x")));
    }
}
